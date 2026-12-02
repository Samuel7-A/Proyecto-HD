package com.lancenter.lancenterhd.service;

import com.lancenter.lancenterhd.enums.EstadoMaquina;
import com.lancenter.lancenterhd.enums.EstadoReserva;
import com.lancenter.lancenterhd.model.Maquina;
import com.lancenter.lancenterhd.model.Reserva;
import com.lancenter.lancenterhd.repository.MaquinaRepository;
import com.lancenter.lancenterhd.repository.ReservaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class ReservaService {

    private static final List<EstadoReserva> ESTADOS_QUE_BLOQUEAN =
            List.of(EstadoReserva.PENDIENTE_PAGO, EstadoReserva.PAGADO);

    private final ReservaRepository reservaRepository;
    private final MaquinaRepository maquinaRepository;

    public ReservaService(ReservaRepository reservaRepository,
                          MaquinaRepository maquinaRepository) {
        this.reservaRepository = reservaRepository;
        this.maquinaRepository = maquinaRepository;
    }

    public void validarHorario(LocalTime inicio, LocalTime fin) {
        if (inicio == null || fin == null) {
            throw new IllegalArgumentException("Debes indicar la hora de inicio y la hora de fin.");
        }
        if (!fin.isAfter(inicio)) {
            throw new IllegalArgumentException("La hora de fin debe ser posterior a la hora de inicio.");
        }
    }

    public boolean estaDisponible(Long maquinaId, LocalDate fecha,
                                  LocalTime inicio, LocalTime fin) {
        validarHorario(inicio, fin);
        if (maquinaId == null || fecha == null) {
            throw new IllegalArgumentException("Debes indicar la máquina y la fecha.");
        }
        Maquina maquina = maquinaRepository.findById(maquinaId)
                .orElseThrow(() -> new IllegalArgumentException("La máquina indicada no existe."));
        if (maquina.getEstado() == EstadoMaquina.MANTENIMIENTO) {
            return false;
        }
        return !haySolapamiento(maquinaId, fecha, inicio, fin);
    }

    /**
     * Bloquea la fila de la máquina durante la comprobación y el guardado.
     * Así, dos solicitudes concurrentes para la misma máquina se procesan
     * secuencialmente y la segunda vuelve a comprobar el solapamiento.
     */
    @Transactional
    public Reserva registrarReserva(Reserva reserva) {
        if (reserva == null || reserva.getMaquinaId() == null || reserva.getFecha() == null) {
            throw new IllegalArgumentException("La reserva debe incluir máquina y fecha.");
        }
        validarHorario(reserva.getHoraInicio(), reserva.getHoraFin());

        Maquina maquina = maquinaRepository.buscarPorIdConBloqueo(reserva.getMaquinaId())
                .orElseThrow(() -> new IllegalArgumentException("La máquina indicada no existe."));
        if (maquina.getEstado() == EstadoMaquina.MANTENIMIENTO) {
            throw new IllegalStateException("La máquina está en mantenimiento y no puede reservarse.");
        }
        if (haySolapamiento(reserva.getMaquinaId(), reserva.getFecha(),
                reserva.getHoraInicio(), reserva.getHoraFin())) {
            throw new IllegalStateException("La máquina ya tiene una reserva en ese horario. Elige otro horario.");
        }

        reserva.setEstado(EstadoReserva.PENDIENTE_PAGO);
        return reservaRepository.save(reserva);
    }

    public List<Maquina> filtrarDisponibles(List<Maquina> maquinas, LocalDate fecha,
                                           LocalTime inicio, LocalTime fin) {
        validarHorario(inicio, fin);
        if (fecha == null) {
            throw new IllegalArgumentException("Debes indicar la fecha de reserva.");
        }
        return maquinas.stream()
                .filter(m -> m.getEstado() != EstadoMaquina.MANTENIMIENTO)
                .filter(m -> !haySolapamiento(m.getId(), fecha, inicio, fin))
                .toList();
    }

    private boolean haySolapamiento(Long maquinaId, LocalDate fecha,
                                    LocalTime inicio, LocalTime fin) {
        return reservaRepository
                .existsByMaquinaIdAndFechaAndEstadoInAndHoraInicioLessThanAndHoraFinGreaterThan(
                        maquinaId, fecha, ESTADOS_QUE_BLOQUEAN, fin, inicio);
    }
}
