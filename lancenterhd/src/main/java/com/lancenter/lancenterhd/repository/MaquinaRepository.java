package com.lancenter.lancenterhd.repository;

import com.lancenter.lancenterhd.model.Maquina;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface MaquinaRepository extends JpaRepository<Maquina, Long> {

    /** Serializa los intentos de reserva concurrentes para una misma máquina. */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select m from Maquina m where m.id = :id")
    Optional<Maquina> buscarPorIdConBloqueo(@Param("id") Long id);
}
