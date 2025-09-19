package com.Hotel.services;

import com.Hotel.domain.Reserva;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public interface ReservaServices {
    //Método para recuperar todos los registros de la tabla
    //reserva, solo áctivos ... o todos.

    public List<Reserva> getReservas();
    
    

    // Se obtiene un Reserva, a partir del id de un reserva
    public Reserva getReserva(Reserva reserva);

    // Se inserta un nuevo reserva si el id del reserva esta vacío
    // Se actualiza un reserva si el id del reserva NO esta vacío
    public void save(Reserva reserva);

    // Se elimina el reserva que tiene el id pasado por parámetro
    public void delete(Reserva reserva);

    public boolean isPeriodoDisponible(Long idHabitacion, LocalDate fechaInicial, LocalDate fechaFinal);
    
    public Long devolverIdUsuario();
    
    public List<Reserva> getReservas(boolean mostrarTodas);
}
