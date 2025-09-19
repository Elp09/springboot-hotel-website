package com.Hotel.dao;

import com.Hotel.domain.Habitacion;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableJpaRepositories
public interface HabitacionDao extends JpaRepository <Habitacion, Long>{
    
    //Recupera el listado de producto que tienen un precio en un rango

    public List<Habitacion> findByPrecioBajoBetweenOrderByIdHabitacion(double precioInf, double precioSup);

    
    //Recupera el listado de producto que tienen un precio en un rango usando JPQL
    @Query(value = "SELECT a FROM Habitacion a "
            + "WHERE a.precioMedio "
            + "BETWEEN :precioInf and :precioSup "
            + "ORDER BY a.idHabitacion ASC")
    public List<Habitacion> consultaJPQL(double precioInf, double precioSup);
    
    //Recupera el listado de producto que tienen un precio en un rango usando SQL
    @Query(nativeQuery = true, value = "SELECT * FROM Habitacion a "
            + "WHERE a.precioMedio "
            + "BETWEEN :precioInf and :precioSup "
            + "ORDER BY a.idHabitacion ASC")
    public List<Habitacion> consultaSQL(double precioInf, double precioSup);
    
}

