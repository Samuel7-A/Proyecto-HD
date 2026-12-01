package com.lancenter.lancenterhd.config;

import com.lancenter.lancenterhd.enums.Rol;
import com.lancenter.lancenterhd.model.Usuario;
import com.lancenter.lancenterhd.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.core.env.Environment;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.nio.charset.StandardCharsets;

@Configuration
@Profile("prod")
public class DatosProduccion {

    @Bean
    CommandLineRunner prepararUsuariosProduccion(
            UsuarioRepository repositorio,
            PasswordEncoder codificador,
            Environment entorno) {

        return args -> {
            crearUsuario(repositorio, codificador, entorno,
                    "ADMIN", Rol.ADMIN);

            crearUsuario(repositorio, codificador, entorno,
                    "OPERADOR", Rol.OPERADOR);
        };
    }

    private void crearUsuario(
            UsuarioRepository repositorio,
            PasswordEncoder codificador,
            Environment entorno,
            String tipo,
            Rol rol) {

        String email = entorno.getProperty(
                "LANRESERVE_" + tipo + "_EMAIL", "").trim();

        String clave = entorno.getProperty(
                "LANRESERVE_" + tipo + "_PASSWORD", "");

        if (email.isBlank() && clave.isBlank()) {
            return;
        }

        if (email.isBlank() || clave.length() < 16
                || clave.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new IllegalStateException(
                    "Configuracion de usuario invalida: " + tipo);
        }

        var existente = repositorio.findByEmail(email);

        if (existente.isPresent()) {
            if (existente.get().getRol() != rol) {
                throw new IllegalStateException(
                        "Conflicto de rol en cuenta: " + tipo);
            }
            return;
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(tipo + " LanReserve");
        usuario.setEmail(email);
        usuario.setPasswordHash(codificador.encode(clave));
        usuario.setRol(rol);

        repositorio.save(usuario);
    }
}