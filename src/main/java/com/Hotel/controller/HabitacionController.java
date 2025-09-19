package com.Hotel.controller;

import com.Hotel.domain.Habitacion;
import com.Hotel.services.HabitacionService;
import com.Hotel.services.impl.FirebaseStorageServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/habitacion")
public class HabitacionController {

    @Autowired
    private HabitacionService habitacionService;

    @GetMapping("/listado")
    public String listado(Model model) {
        var lista = habitacionService.getHabitaciones(false);
        model.addAttribute("habitaciones", lista);
        model.addAttribute("totalHabitaciones", lista.size());

        return "habitacion/listado";    
    }
    
    @Autowired
    private FirebaseStorageServiceImpl firebaseStorageService;
    
    @PostMapping("/guardar")
    public String habitacionGuardar(Habitacion habitacion,
            @RequestParam("imagenFile") MultipartFile imagenFile) {        
        if (!imagenFile.isEmpty()) {
            habitacionService.save(habitacion);
            habitacion.setRutaImagen1(
                    firebaseStorageService.cargaImagen(
                            imagenFile, 
                            "habitacion", 
                            habitacion.getIdHabitacion()));
        }
        habitacionService.save(habitacion);
        return "redirect:/habitacion/listado";
    }

    @GetMapping("/eliminar/{idHabitacion}")
    public String habitacionEliminar(Habitacion habitacion) {
        habitacionService.delete(habitacion);
        return "redirect:/habitacion/listado";
    }

    @GetMapping("/modificar/{idHabitacion}")
    public String habitacionModificar(Habitacion habitacion, Model model) {
        habitacion = habitacionService.getHabitacion(habitacion);
        model.addAttribute("habitacion", habitacion);
        return "/habitacion/modifica";
    }
    
    @GetMapping("/detalle/{idHabitacion}")
    public String verDetalle(Habitacion habitacion, Model model) {
        habitacion = habitacionService.getHabitacion(habitacion);
        model.addAttribute("habitacion", habitacion);
        return "habitacion/detalle"; 
    }       
}
