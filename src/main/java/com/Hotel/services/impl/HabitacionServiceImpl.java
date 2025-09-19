package com.Hotel.services.impl;

import com.Hotel.dao.HabitacionDao;
import com.Hotel.domain.Habitacion;
import com.Hotel.services.HabitacionService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HabitacionServiceImpl implements HabitacionService{
    
    @Autowired
    private HabitacionDao habitacionDao;
    
    @Override
    @Transactional(readOnly = true)   //transacción para que solo se lea la base de datos
    public List<Habitacion> getHabitaciones(boolean disponible) {
        var lista = habitacionDao.findAll();      
        if(disponible){
            //se debe eliminar los inactivos
            lista.removeIf(c -> !c.isDisponible());
        }
                    
        return lista;        
    }
    
    @Override
    @Transactional(readOnly = true)
    public Habitacion getHabitacion(Habitacion habitacion) {
        return habitacionDao.findById(habitacion.getIdHabitacion()).orElse(null);
    }

    @Override
    @Transactional
    public void save(Habitacion habitacion) {
        habitacionDao.save(habitacion);
    }

    @Override
    @Transactional
    public void delete(Habitacion habitacion) {
        habitacionDao.delete(habitacion);
    }

@Override
    @Transactional(readOnly = true)
    public List<Habitacion> consultaAmpliada(double precioInf, double precioSup){

        return habitacionDao.findByPrecioBajoBetweenOrderByIdHabitacion(precioInf, precioSup);

    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Habitacion> consultaJPQL(double precioInf, double precioSup){
        return habitacionDao.consultaJPQL(precioInf, precioSup);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Habitacion> consultaSQL(double precioInf, double precioSup){
        return habitacionDao.consultaSQL(precioInf, precioSup);
    }     
}
