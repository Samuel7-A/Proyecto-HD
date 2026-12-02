package com.lancenter.lancenterhd.repository;

import com.lancenter.lancenterhd.enums.EstadoReserva;
import com.lancenter.lancenterhd.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/** Acceso a reservas y consultas de disponibilidad por horario. */
public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    /**
     * Busca reservas del mismo equipo y fecha cuyo intervalo [inicio, fin)
     * se cruza con el intervalo solicitado [horaInicio, horaFin).
     */
    boolean existsByMaquinaIdAndFechaAndEstadoInAndHoraInicioLessThanAndHoraFinGreaterThan(
            Long maquinaId,
            LocalDate fecha,
            List<EstadoReserva> estados,
            LocalTime horaFin,
            LocalTime horaInicio);
}
