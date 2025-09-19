package com.Hotel.dao;

import com.Hotel.domain.Reserva;
import java.time.LocalDate;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.query.Param;

@EnableJpaRepositories
public interface ReservaDao
        extends JpaRepository<Reserva, Long> {

    @Query(nativeQuery = true, value = "SELECT * FROM reserva r "
            + "WHERE r.id_habitacion = :idHabitacion "
            + "AND (r.fecha_inicial <= :fechaFinal "
            + "AND r.fecha_final >= :fechaInicial)")
    public List<Reserva> findReservasSolapadas(@Param("idHabitacion") Long idHabitacion,
            @Param("fechaInicial") LocalDate fechaInicial,
            @Param("fechaFinal") LocalDate fechaFinal);

    public List<Reserva> findByFechaInicialAfterOrderByFechaInicialAsc(LocalDate fecha);

    List<Reserva> findAll();  // Obtener todas las reservas
    List<Reserva> findByFechaInicialAfter(LocalDate fecha);  // Obtener las reservas después de una fecha específica

}
