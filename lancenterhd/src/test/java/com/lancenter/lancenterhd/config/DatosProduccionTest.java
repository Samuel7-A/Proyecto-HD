package com.lancenter.lancenterhd.config;

import com.lancenter.lancenterhd.enums.Rol;
import com.lancenter.lancenterhd.model.Usuario;
import com.lancenter.lancenterhd.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.mock.env.MockEnvironment;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class DatosProduccionTest {
    private final UsuarioRepository repo = mock(UsuarioRepository.class);
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    private final DatosProduccion datos = new DatosProduccion();
    private final MockEnvironment env = new MockEnvironment();
    // Valores ficticios utilizados exclusivamente por pruebas unitarias.
    private static final String CLAVE = "Prueba-Solo-Test-2026!";

    @Test
    void noCreaCuentasSinVariables() throws Exception {
        datos.prepararUsuariosProduccion(repo, encoder, env).run();
        verifyNoInteractions(repo);
    }

    @Test
    void creaCuentasConRolesYHash() throws Exception {
        env.setProperty("LANRESERVE_ADMIN_EMAIL", "admin@example.invalid");
        env.setProperty("LANRESERVE_ADMIN_PASSWORD", CLAVE);
        env.setProperty("LANRESERVE_OPERADOR_EMAIL", "operador@example.invalid");
        env.setProperty("LANRESERVE_OPERADOR_PASSWORD", CLAVE + "-op");
        when(repo.findByEmail(any())).thenReturn(Optional.empty());
        datos.prepararUsuariosProduccion(repo, encoder, env).run();
        ArgumentCaptor<Usuario> captor = ArgumentCaptor.forClass(Usuario.class);
        verify(repo, times(2)).save(captor.capture());
        List<Usuario> usuarios = captor.getAllValues();
        assertEquals(Rol.ADMIN, usuarios.get(0).getRol());
        assertEquals(Rol.OPERADOR, usuarios.get(1).getRol());
        assertNotEquals(CLAVE, usuarios.get(0).getPasswordHash());
        assertTrue(encoder.matches(CLAVE, usuarios.get(0).getPasswordHash()));
        assertTrue(encoder.matches(CLAVE + "-op", usuarios.get(1).getPasswordHash()));
    }

    @Test
    void rechazaClaveDebil() {
        env.setProperty("LANRESERVE_ADMIN_EMAIL", "admin@example.invalid");
        env.setProperty("LANRESERVE_ADMIN_PASSWORD", "corta");
        assertThrows(IllegalStateException.class,
                () -> datos.prepararUsuariosProduccion(repo, encoder, env).run());
        verify(repo, never()).save(any());
    }

    @Test
    void noSobrescribeCuentaExistente() throws Exception {
        env.setProperty("LANRESERVE_ADMIN_EMAIL", "admin@example.invalid");
        env.setProperty("LANRESERVE_ADMIN_PASSWORD", CLAVE);
        Usuario existente = new Usuario();
        existente.setRol(Rol.ADMIN);
        when(repo.findByEmail("admin@example.invalid")).thenReturn(Optional.of(existente));
        datos.prepararUsuariosProduccion(repo, encoder, env).run();
        verify(repo, never()).save(any());
    }

    @Test
    void rechazaConflictoDeRol() {
        env.setProperty("LANRESERVE_ADMIN_EMAIL", "admin@example.invalid");
        env.setProperty("LANRESERVE_ADMIN_PASSWORD", CLAVE);
        Usuario existente = new Usuario();
        existente.setRol(Rol.CLIENTE);
        when(repo.findByEmail("admin@example.invalid")).thenReturn(Optional.of(existente));
        assertThrows(IllegalStateException.class,
                () -> datos.prepararUsuariosProduccion(repo, encoder, env).run());
        verify(repo, never()).save(any());
    }
}
