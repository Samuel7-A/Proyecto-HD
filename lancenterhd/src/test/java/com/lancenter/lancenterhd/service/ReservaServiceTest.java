package com.lancenter.lancenterhd.service;

import com.lancenter.lancenterhd.enums.EstadoMaquina;
import com.lancenter.lancenterhd.enums.EstadoReserva;
import com.lancenter.lancenterhd.model.Maquina;
import com.lancenter.lancenterhd.model.Reserva;
import com.lancenter.lancenterhd.repository.MaquinaRepository;
import com.lancenter.lancenterhd.repository.ReservaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class ReservaServiceTest {

    private static final LocalDate FECHA = LocalDate.of(2026, 11, 30);
    private static final LocalTime INICIO = LocalTime.of(10, 0);
    private static final LocalTime FIN = LocalTime.of(11, 0);

    private ReservaRepository reservaRepository;
    private MaquinaRepository maquinaRepository;
    private ReservaService service;

    @BeforeEach
    void setUp() {
        reservaRepository = mock(ReservaRepository.class);
        maquinaRepository = mock(MaquinaRepository.class);
        service = new ReservaService(reservaRepository, maquinaRepository);
    }

    @Test
    void rechazaHoraFinIgualAlInicio() {
        assertThrows(IllegalArgumentException.class,
                () -> service.validarHorario(INICIO, INICIO));
    }

    @Test
    void rechazaHoraFinAnteriorAlInicio() {
        assertThrows(IllegalArgumentException.class,
                () -> service.validarHorario(FIN, INICIO));
    }

    @Test
    void rechazaHorasNulas() {
        assertThrows(IllegalArgumentException.class,
                () -> service.validarHorario(null, FIN));
    }

    @Test
    void devuelveDisponibleCuandoNoHayCruce() {
        when(maquinaRepository.findById(1L)).thenReturn(Optional.of(maquina(EstadoMaquina.DISPONIBLE)));
        when(reservaRepository.existsByMaquinaIdAndFechaAndEstadoInAndHoraInicioLessThanAndHoraFinGreaterThan(
                anyLong(), any(LocalDate.class), anyList(), any(LocalTime.class), any(LocalTime.class)))
                .thenReturn(false);

        assertTrue(service.estaDisponible(1L, FECHA, INICIO, FIN));
    }

    @Test
    void devuelveNoDisponibleCuandoHayCruce() {
        when(maquinaRepository.findById(1L)).thenReturn(Optional.of(maquina(EstadoMaquina.DISPONIBLE)));
        when(reservaRepository.existsByMaquinaIdAndFechaAndEstadoInAndHoraInicioLessThanAndHoraFinGreaterThan(
                anyLong(), any(LocalDate.class), anyList(), any(LocalTime.class), any(LocalTime.class)))
                .thenReturn(true);

        assertFalse(service.estaDisponible(1L, FECHA,
                LocalTime.of(10, 30), LocalTime.of(11, 30)));
    }

    @Test
    void maquinaEnMantenimientoNoEstaDisponible() {
        when(maquinaRepository.findById(1L)).thenReturn(Optional.of(maquina(EstadoMaquina.MANTENIMIENTO)));

        assertFalse(service.estaDisponible(1L, FECHA, INICIO, FIN));
        verifyNoInteractions(reservaRepository);
    }

    @Test
    void registraReservaCuandoElHorarioEstaLibre() {
        when(maquinaRepository.buscarPorIdConBloqueo(1L))
                .thenReturn(Optional.of(maquina(EstadoMaquina.DISPONIBLE)));
        when(reservaRepository.existsByMaquinaIdAndFechaAndEstadoInAndHoraInicioLessThanAndHoraFinGreaterThan(
                eq(1L), eq(FECHA), anyList(), eq(FIN), eq(INICIO))).thenReturn(false);
        when(reservaRepository.save(any(Reserva.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Reserva reserva = reserva();
        Reserva resultado = service.registrarReserva(reserva);

        assertSame(reserva, resultado);
        assertEquals(EstadoReserva.PENDIENTE_PAGO, resultado.getEstado());
        verify(maquinaRepository).buscarPorIdConBloqueo(1L);
        verify(reservaRepository).save(reserva);
    }

    @Test
    void rechazaReservaCuandoExisteUnHorarioSolapado() {
        when(maquinaRepository.buscarPorIdConBloqueo(1L))
                .thenReturn(Optional.of(maquina(EstadoMaquina.DISPONIBLE)));
        when(reservaRepository.existsByMaquinaIdAndFechaAndEstadoInAndHoraInicioLessThanAndHoraFinGreaterThan(
                eq(1L), eq(FECHA), anyList(), eq(FIN), eq(INICIO))).thenReturn(true);

        assertThrows(IllegalStateException.class, () -> service.registrarReserva(reserva()));
        verify(reservaRepository, never()).save(any(Reserva.class));
    }

    @Test
    void rechazaReservaSiLaMaquinaEstaEnMantenimiento() {
        when(maquinaRepository.buscarPorIdConBloqueo(1L))
                .thenReturn(Optional.of(maquina(EstadoMaquina.MANTENIMIENTO)));

        assertThrows(IllegalStateException.class, () -> service.registrarReserva(reserva()));
        verifyNoInteractions(reservaRepository);
    }

    @Test
    void rechazaReservaSiLaMaquinaNoExiste() {
        when(maquinaRepository.buscarPorIdConBloqueo(1L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> service.registrarReserva(reserva()));
        verifyNoInteractions(reservaRepository);
    }

    private Maquina maquina(EstadoMaquina estado) {
        Maquina maquina = new Maquina("M-01", "PC Gamer", estado);
        maquina.setId(1L);
        return maquina;
    }

    private Reserva reserva() {
        Reserva reserva = new Reserva();
        reserva.setUsuarioId(7L);
        reserva.setMaquinaId(1L);
        reserva.setFecha(FECHA);
        reserva.setHoraInicio(INICIO);
        reserva.setHoraFin(FIN);
        return reserva;
    }
}
