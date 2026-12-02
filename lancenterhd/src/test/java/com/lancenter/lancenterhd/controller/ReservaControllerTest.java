package com.lancenter.lancenterhd.controller;

import com.lancenter.lancenterhd.enums.EstadoMaquina;
import com.lancenter.lancenterhd.model.Maquina;
import com.lancenter.lancenterhd.repository.MaquinaRepository;
import com.lancenter.lancenterhd.repository.ReservaRepository;
import com.lancenter.lancenterhd.security.SesionUsuario;
import com.lancenter.lancenterhd.service.ReservaService;
import org.junit.jupiter.api.Test;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ReservaControllerTest {

    private final ReservaRepository reservaRepository = mock(ReservaRepository.class);
    private final MaquinaRepository maquinaRepository = mock(MaquinaRepository.class);
    private final SesionUsuario sesionUsuario = mock(SesionUsuario.class);
    private final ReservaService reservaService = mock(ReservaService.class);
    private final ReservaController controller =
            new ReservaController(reservaRepository, maquinaRepository, sesionUsuario, reservaService);

    @Test
    void mostrarFormularioCargaMaquinaFechaYHoraInicioAlModelo() {
        Model modelo = mock(Model.class);
        RedirectAttributes redireccion = mock(RedirectAttributes.class);
        Maquina maquina = new Maquina("M-01", "PC Gamer", EstadoMaquina.DISPONIBLE);
        maquina.setId(1L);

        when(maquinaRepository.findById(1L)).thenReturn(Optional.of(maquina));

        String vista = controller.mostrarFormulario(1L, "2026-11-30", "18:00", "19:00", modelo, redireccion);

        assertEquals("cliente/reservar", vista);
        verify(modelo).addAttribute("maquina", maquina);
        verify(modelo).addAttribute("fecha", "2026-11-30");
        verify(modelo).addAttribute("horaInicio", "18:00");
        verify(modelo).addAttribute("horaFin", "19:00");
    }

    @Test
    void mostrarFormularioRedirigeSiMaquinaNoExiste() {
        Model modelo = mock(Model.class);
        RedirectAttributes redireccion = mock(RedirectAttributes.class);

        when(maquinaRepository.findById(999L)).thenReturn(Optional.empty());

        String vista = controller.mostrarFormulario(999L, "2026-11-30", "18:00", "19:00", modelo, redireccion);

        assertEquals("redirect:/cliente/disponibilidad", vista);
        verify(redireccion).addFlashAttribute("error", "La maquina indicada no existe.");
    }
}
