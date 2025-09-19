package com.Hotel.controller;

import com.Hotel.dao.UsuarioDao;
import com.Hotel.domain.Reserva;
import com.Hotel.domain.Usuario;
import com.Hotel.services.ReservaServices;
import com.Hotel.services.UsuarioService;
import com.Hotel.services.impl.FirebaseStorageServiceImpl;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/reserva")
public class ReservaController {

    @Autowired
    private ReservaServices reservaService;

    @Autowired
    private FirebaseStorageServiceImpl firebaseStorageService;

    @GetMapping("/listado")
    public String listado(Model model, @RequestParam(defaultValue = "false") boolean mostrarTodas) {
        List<Reserva> lista = reservaService.getReservas(mostrarTodas);
        

        model.addAttribute("reservas", lista);  // Añadir la lista de reservas al modelo
        model.addAttribute("totalReservas", lista.size());  // Añadir el total de reservas al modelo
        return "/reserva/listado";  // Retorna la vista con el listado de reservas
    }

    @GetMapping("/agregar")
    public String mostrarFormularioAgregarReserva(Model model) {
        // Verificar si la 'reserva' ya está en el modelo
//        if (reservaService.devolverIdUsuario() == null) {
//            System.out.println("\n\n\n\n" + "Problema usuario: " + reservaService.devolverIdUsuario() + "\n\n\n\n");
//            model.addAttribute("sinIniciar", true);
//            return "/reserva/agregar";
//        }
        if (!model.containsAttribute("reserva")) {
            // Si no está en el modelo, crear una nueva instancia de Reserva
            Reserva reserva = new Reserva();
            model.addAttribute("reserva", reserva);
        }

        // Retornar la vista del formulario
        return "/reserva/agregar";
    }

    @PostMapping("/consultarDisponibilidad")
    public String consultarDisponibilidad(@ModelAttribute("reserva") Reserva reserva, Model model) {
        // Verificar si el periodo de fechas está disponible
        boolean fechasDisponibles = reservaService.isPeriodoDisponible(reserva.getIdHabitacion(), reserva.getFechaInicial(), reserva.getFechaFinal());

        if (!fechasDisponibles) {
            // Si no están disponibles, agregar el atributo para mostrar el mensaje
            model.addAttribute("fechaNoDisponible", true);
            return "/reserva/agregar";  // Redirigir a la vista de agregar reserva con mensaje
        }

        // Si las fechas están disponibles, agregar atributo para mostrar el botón
        model.addAttribute("fechaDisponible", true);

        model.addAttribute("reserva", reserva);  // Pasar la reserva para que esté disponible en la siguiente vista

        return "/reserva/agregar";  // Quedarse en la misma vista para mostrar el botón de reserva
    }

    @GetMapping("/reservar")
    public String mostrarReserva(
            @RequestParam("idHabitacion") Long idHabitacion,
            @RequestParam("fechaInicial") String fechaInicial,
            @RequestParam("fechaFinal") String fechaFinal,
            Model model) {
        Long idUsuario = reservaService.devolverIdUsuario();
        System.out.println(idUsuario);
        // Crear la reserva con los datos proporcionados
        Reserva reserva = new Reserva();
        if (idUsuario == null) {

            model.addAttribute("sinIniciar", true);

        }

        reserva.setIdUsuario(idUsuario);
        reserva.setIdHabitacion(idHabitacion);
        reserva.setFechaInicial(LocalDate.parse(fechaInicial));
        reserva.setFechaFinal(LocalDate.parse(fechaFinal));
        model.addAttribute("reserva", reserva);
        return "/reserva/reservar";
//        }

        // Página donde procederás con la reserva
    }

    @PostMapping("/guardar")
    public String guardarReserva(@ModelAttribute("reserva") Reserva reserva, Model model
    ) {
        // Verificar la disponibilidad nuevamente antes de guardar (esto puede no ser necesario si ya lo verificaste antes)
        if (!reservaService.isPeriodoDisponible(reserva.getIdHabitacion(), reserva.getFechaInicial(), reserva.getFechaFinal())) {
            model.addAttribute("fechaNoDisponible", true);
            return "/reserva/agregar";
        }
        // Guardar la reserva en la base de datos
        reservaService.save(reserva);

        // Agregar un mensaje de éxito
        model.addAttribute("reservaExitoso", true);
        return "/reserva/agregar";  // Redirigir a una página de confirmación
    }

    @GetMapping("/eliminar/{idReserva}")
    public String reservaEliminar(Reserva reserva) {
        reservaService.delete(reserva);
        return "redirect:/reserva/listado";
    }

    @GetMapping("/modificar/{idReserva}")
    public String reservaModificar(Reserva reserva, Model model) {
        reserva = reservaService.getReserva(reserva);
        model.addAttribute("reserva", reserva);
        return "/reserva/modifica";
    }
}
