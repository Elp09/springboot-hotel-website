package com.Hotel.services.impl;

import com.Hotel.dao.ReservaDao;
import com.Hotel.dao.UsuarioDao;
import com.Hotel.domain.Reserva;
import com.Hotel.domain.Usuario;
import com.Hotel.services.ReservaServices;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReservaServiceImpl implements ReservaServices {

    @Autowired //igual al bean, pero en vez de ser personal es para todos
    private ReservaDao reservaDao;

    @Override
    @Transactional(readOnly = true) //para decir que se va a generar una transaccion de solo lectura, las de lectura son mas rapidas
    public List<Reserva> getReservas() {
        LocalDate hoy = LocalDate.now(); // La fecha actual usando LocalDate
        var lista = reservaDao.findByFechaInicialAfterOrderByFechaInicialAsc(hoy);  // Asumiendo que 'fechaInicial' es de tipo LocalDate
        return lista;
    }
    
    @Override
    public List<Reserva> getReservas(boolean mostrarTodas) {
        if (mostrarTodas) {
            return reservaDao.findAll();  // Obtener todas las reservas
        } else {
            LocalDate hoy = LocalDate.now();
            return reservaDao.findByFechaInicialAfter(hoy);  // Obtener reservas desde hoy
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Reserva getReserva(Reserva reserva) {
        return reservaDao.findById(reserva.getIdReserva()).orElse(null);
    }

    @Override
    @Transactional
    public void save(Reserva reserva) {
        reservaDao.save(reserva);
    }

    @Override
    @Transactional
    public void delete(Reserva reserva) {
        reservaDao.delete(reserva);
    }

    public boolean isPeriodoDisponible(Long idHabitacion, LocalDate fechaInicial, LocalDate fechaFinal) {
        List<Reserva> reservasSolapadas = reservaDao.findReservasSolapadas(idHabitacion, fechaInicial, fechaFinal);
        return reservasSolapadas.isEmpty();
    }

    @Autowired
    private UsuarioDao usuarioDao;

    @Override
    public Long devolverIdUsuario() {
        // Obtener el nombre de usuario del contexto de seguridad
        String username = "";
        var authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null) {
            var principal = authentication.getPrincipal();
            if (principal instanceof UserDetails userDetails) {
                username = userDetails.getUsername();
            } else {
                if (principal != null) {
                    username = principal.toString();
                }
            }
        } else {
            System.out.println("No hay autenticación activa...");
            return null;
        }

        if (username.isBlank()) {
            System.out.println("username en blanco...");
            return null;
        }

        Usuario usuario = usuarioDao.findByUsername(username);
        if (usuario == null) {
            System.out.println("Usuario no existe en usuarios...");
            return null;
        }
        return usuario.getIdUsuario();
    }

}
