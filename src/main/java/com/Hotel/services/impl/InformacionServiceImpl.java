package com.Hotel.services.impl;

import com.Hotel.dao.InformacionDao;
import com.Hotel.domain.Informacion;
import com.Hotel.services.InformacionService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InformacionServiceImpl implements InformacionService {

    @Autowired //igual al bean, pero en vez de ser personal es para todos
    private InformacionDao informacionDao;

    @Override
    @Transactional(readOnly = true) //para decir que se va a generar una transaccion de solo lectura, las de lectura son mas rapidas
    public List<Informacion> getInformaciones(boolean activo) {
        var lista = informacionDao.findAll();
        return lista;
    }

    @Override
    @Transactional(readOnly = true)
    public Informacion getInformacion(Informacion informacion) {
        return informacionDao.findById(informacion.getIdInformacion()).orElse(null);
    }

    @Override
    @Transactional
    public void save(Informacion informacion) {
        informacionDao.save(informacion);
    }

}
