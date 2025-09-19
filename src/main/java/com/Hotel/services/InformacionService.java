package com.Hotel.services;

import com.Hotel.domain.Informacion;
import java.util.List;

public interface InformacionService {
    //Método para recuperar todos los registros de la tabla
    //informacion, solo áctivos ... o todos.

    public List<Informacion> getInformaciones(boolean activo);

    // Se obtiene un Informacion, a partir del id de un informacion
    public Informacion getInformacion(Informacion informacion);

    // Se inserta un nuevo informacion si el id del informacion esta vacío
    // Se actualiza un informacion si el id del informacion NO esta vacío
    public void save(Informacion informacion);

     
}
