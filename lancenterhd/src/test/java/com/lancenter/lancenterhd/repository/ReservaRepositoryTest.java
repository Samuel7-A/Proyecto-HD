package com.lancenter.lancenterhd.repository;

import com.lancenter.lancenterhd.enums.Canal;
import com.lancenter.lancenterhd.enums.EstadoReserva;
import com.lancenter.lancenterhd.model.Reserva;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Verifica que ReservaRepository es detectado por Spring Data JPA y que la
 * entidad Reserva se persiste y se recupera correctamente usando la base de
 * datos H2 en memoria configurada para las pruebas.
 */
@DataJpaTest
class ReservaRepositoryTest {

    @Autowired
    private ReservaRepository reservaRepository;

    @Test
    void guardaYRecuperaUnaReservaPorId() {
        Reserva reserva = new Reserva();
        reserva.setUsuarioId(1L);
        reserva.setMaquinaId(2L);
        reserva.setFecha(LocalDate.of(2026, 10, 20));
        reserva.setHoraInicio(LocalTime.of(18, 0));
        reserva.setHoraFin(LocalTime.of(19, 0));
        reserva.setEstado(EstadoReserva.PENDIENTE_PAGO);
        reserva.setCanal(Canal.WEB);
        reserva.setCosto(new BigDecimal("5.00"));

        Reserva guardada = reservaRepository.save(reserva);

        assertNotNull(guardada.getId(), "La reserva debe recibir un id autogenerado");

        Optional<Reserva> recuperada = reservaRepository.findById(guardada.getId());
        assertTrue(recuperada.isPresent(), "La reserva guardada debe poder recuperarse por id");

        Reserva valor = recuperada.get();
        assertEquals(1L, valor.getUsuarioId());
        assertEquals(2L, valor.getMaquinaId());
        assertEquals(LocalDate.of(2026, 10, 20), valor.getFecha());
        assertEquals(LocalTime.of(18, 0), valor.getHoraInicio());
        assertEquals(LocalTime.of(19, 0), valor.getHoraFin());
        assertEquals(EstadoReserva.PENDIENTE_PAGO, valor.getEstado());
        assertEquals(Canal.WEB, valor.getCanal());
        assertEquals(0, new BigDecimal("5.00").compareTo(valor.getCosto()));
    }
    @Test
    void detectaReservaPendienteQueSeSolapa() {
        Reserva reserva = crearReserva(LocalTime.of(0, 2), LocalTime.of(1, 2), EstadoReserva.PENDIENTE_PAGO);
        reservaRepository.saveAndFlush(reserva);

        boolean existe = reservaRepository
                .existsByMaquinaIdAndFechaAndEstadoInAndHoraInicioLessThanAndHoraFinGreaterThan(
                        2L, LocalDate.of(2026, 10, 20),
                        List.of(EstadoReserva.PENDIENTE_PAGO, EstadoReserva.PAGADO),
                        LocalTime.of(1, 7), LocalTime.of(0, 7));

        assertTrue(existe);
    }

    @Test
    void permiteIntervalosConsecutivos() {
        Reserva reserva = crearReserva(LocalTime.of(0, 2), LocalTime.of(1, 2), EstadoReserva.PENDIENTE_PAGO);
        reservaRepository.saveAndFlush(reserva);

        boolean existe = reservaRepository
                .existsByMaquinaIdAndFechaAndEstadoInAndHoraInicioLessThanAndHoraFinGreaterThan(
                        2L, LocalDate.of(2026, 10, 20),
                        List.of(EstadoReserva.PENDIENTE_PAGO, EstadoReserva.PAGADO),
                        LocalTime.of(2, 2), LocalTime.of(1, 2));

        org.junit.jupiter.api.Assertions.assertFalse(existe);
    }

    @Test
    void reservasPagadasTambienBloqueanElHorario() {
        Reserva reserva = crearReserva(LocalTime.of(0, 2), LocalTime.of(1, 2), EstadoReserva.PAGADO);
        reservaRepository.saveAndFlush(reserva);

        boolean existe = reservaRepository
                .existsByMaquinaIdAndFechaAndEstadoInAndHoraInicioLessThanAndHoraFinGreaterThan(
                        2L, LocalDate.of(2026, 10, 20),
                        List.of(EstadoReserva.PENDIENTE_PAGO, EstadoReserva.PAGADO),
                        LocalTime.of(1, 7), LocalTime.of(0, 7));

        assertTrue(existe);
    }

    @Test
    void unaReservaDeOtraMaquinaNoBloqueaElHorario() {
        Reserva reserva = crearReserva(LocalTime.of(0, 2), LocalTime.of(1, 2), EstadoReserva.PENDIENTE_PAGO);
        reserva.setMaquinaId(3L);
        reservaRepository.saveAndFlush(reserva);

        boolean existe = reservaRepository
                .existsByMaquinaIdAndFechaAndEstadoInAndHoraInicioLessThanAndHoraFinGreaterThan(
                        2L, LocalDate.of(2026, 10, 20),
                        List.of(EstadoReserva.PENDIENTE_PAGO, EstadoReserva.PAGADO),
                        LocalTime.of(1, 7), LocalTime.of(0, 7));

        org.junit.jupiter.api.Assertions.assertFalse(existe);
    }

    @Test
    void unaReservaDeOtraFechaNoBloqueaElHorario() {
        Reserva reserva = crearReserva(LocalTime.of(0, 2), LocalTime.of(1, 2), EstadoReserva.PENDIENTE_PAGO);
        reserva.setFecha(LocalDate.of(2026, 10, 21));
        reservaRepository.saveAndFlush(reserva);

        boolean existe = reservaRepository
                .existsByMaquinaIdAndFechaAndEstadoInAndHoraInicioLessThanAndHoraFinGreaterThan(
                        2L, LocalDate.of(2026, 10, 20),
                        List.of(EstadoReserva.PENDIENTE_PAGO, EstadoReserva.PAGADO),
                        LocalTime.of(1, 7), LocalTime.of(0, 7));

        org.junit.jupiter.api.Assertions.assertFalse(existe);
    }

    @Test
    void reservasCanceladasNoBloqueanElHorario() {
        Reserva reserva = crearReserva(LocalTime.of(0, 2), LocalTime.of(1, 2), EstadoReserva.CANCELADA);
        reservaRepository.saveAndFlush(reserva);

        boolean existe = reservaRepository
                .existsByMaquinaIdAndFechaAndEstadoInAndHoraInicioLessThanAndHoraFinGreaterThan(
                        2L, LocalDate.of(2026, 10, 20),
                        List.of(EstadoReserva.PENDIENTE_PAGO, EstadoReserva.PAGADO),
                        LocalTime.of(1, 7), LocalTime.of(0, 7));

        org.junit.jupiter.api.Assertions.assertFalse(existe);
    }

    private Reserva crearReserva(LocalTime inicio, LocalTime fin, EstadoReserva estado) {
        Reserva reserva = new Reserva();
        reserva.setUsuarioId(1L);
        reserva.setMaquinaId(2L);
        reserva.setFecha(LocalDate.of(2026, 10, 20));
        reserva.setHoraInicio(inicio);
        reserva.setHoraFin(fin);
        reserva.setEstado(estado);
        reserva.setCanal(Canal.WEB);
        reserva.setCosto(new BigDecimal("5.00"));
        return reserva;
    }

}
