package com.lancenter.lancenterhd.controller;

import com.lancenter.lancenterhd.model.Maquina;
import com.lancenter.lancenterhd.service.MaquinaService;
import com.lancenter.lancenterhd.service.ReservaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;

@Controller
public class DisponibilidadController {

    private final MaquinaService maquinaService;
    private final ReservaService reservaService;

    public DisponibilidadController(MaquinaService maquinaService, ReservaService reservaService) {
        this.maquinaService = maquinaService;
        this.reservaService = reservaService;
    }

    @GetMapping("/cliente/disponibilidad")
    public String disponibilidad(@RequestParam(required = false) String fecha,
                                  @RequestParam(required = false) String horaInicio,
                                  @RequestParam(required = false) String horaFin,
                                  Model model) {
        List<Maquina> maquinas = maquinaService.listarTodas();
        boolean hayCriterios = esTexto(fecha) || esTexto(horaInicio) || esTexto(horaFin);

        if (hayCriterios) {
            if (!esTexto(fecha) || !esTexto(horaInicio) || !esTexto(horaFin)) {
                model.addAttribute("error", "Completa la fecha, la hora de inicio y la hora de fin.");
                maquinas = List.of();
            } else {
                try {
                    maquinas = reservaService.filtrarDisponibles(maquinas,
                            LocalDate.parse(fecha), LocalTime.parse(horaInicio), LocalTime.parse(horaFin));
                } catch (IllegalArgumentException | DateTimeParseException ex) {
                    model.addAttribute("error", ex.getMessage() == null
                            ? "Ingresa una fecha y un horario válidos." : ex.getMessage());
                    maquinas = List.of();
                }
            }
        }

        model.addAttribute("maquinas", maquinas);
        model.addAttribute("fechaSeleccionada", fecha);
        model.addAttribute("horaInicioSeleccionada", horaInicio);
        model.addAttribute("horaFinSeleccionada", horaFin);
        return "cliente/disponibilidad";
    }

    private boolean esTexto(String valor) {
        return valor != null && !valor.isBlank();
    }
}
