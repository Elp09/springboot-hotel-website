package com.Hotel.services;

import com.Hotel.domain.Habitacion;
import java.util.List;

public interface HabitacionService {
    //Método para recuperar todos los registros de la tabla
    // Categoría, sólo activos... o todos.
    
    public List <Habitacion> getHabitaciones(boolean disponible);
    
    // Se obtiene un Habitacion, a partir del id de un habitacion
    public Habitacion getHabitacion(Habitacion habitacion);
    
    // Se inserta un nuevo habitacion si el id del habitacion esta vacío
    // Se actualiza un habitacion si el id del habitacion NO esta vacío
    public void save(Habitacion habitacion);
    
    // Se elimina el habitacion que tiene el id pasado por parámetro
    public void delete(Habitacion habitacion);
    
    public List<Habitacion> consultaAmpliada(double precioInf, double precioSup);
        
    public List<Habitacion> consultaJPQL(double precioInf, double precioSup);
    
    public List<Habitacion> consultaSQL(double precioInf, double precioSup);
       
}
