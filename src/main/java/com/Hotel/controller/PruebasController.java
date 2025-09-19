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
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Controller
@RequestMapping("/pruebas")
public class PruebasController{
    
    @Autowired
    private HabitacionService habitacionService;
    
    @GetMapping("/listado")
    public String listado(Model model){
       
        var habitaciones = habitacionService.getHabitaciones(true);
        model.addAttribute("habitaciones", habitaciones);

        return "/pruebas/listado";
    }
       
    @GetMapping("/listado/{idHabitacion}")
    public String listado(Habitacion habitacion, Model model) {
        
        var habitaciones = habitacionService.getHabitaciones(true);
        model.addAttribute("habitaciones", habitaciones);
        return "/pruebas/listado";
    }
    
    @GetMapping("/listado2")
    public String listado2(Model model){
        var lista = habitacionService.getHabitaciones(false);
        model.addAttribute("productos", lista);
        
        return "/pruebas/listado2";
    }
    
    @PostMapping("/consultaAmpliada")
    public String consultaAmpliada(
            @RequestParam(value ="precioInf") double precioInf,
            @RequestParam(value ="precioSup") double precioSup,
            Model model){
        var lista = habitacionService.consultaAmpliada(precioInf, precioSup);
        model.addAttribute("productos", lista);
        model.addAttribute("precioInf", precioInf);
        model.addAttribute("precioSup", precioSup);
        return "/pruebas/listado2";
    }
    
    @PostMapping("/consultaJPQL")
    public String consultaJPQL(
            @RequestParam(value ="precioInf") double precioInf,
            @RequestParam(value ="precioSup") double precioSup,
            Model model){
        var lista = habitacionService.consultaJPQL(precioInf, precioSup);
        model.addAttribute("productos", lista);
        model.addAttribute("precioInf", precioInf);
        model.addAttribute("precioSup", precioSup);
        return "/pruebas/listado2";
    }
    
    @PostMapping("/consultaSQL")
    public String consultaSQL(
            @RequestParam(value ="precioInf") double precioInf,
            @RequestParam(value ="precioSup") double precioSup,
            Model model){
        var lista = habitacionService.consultaSQL(precioInf, precioSup);
        model.addAttribute("productos", lista);
        model.addAttribute("precioInf", precioInf);
        model.addAttribute("precioSup", precioSup);
        return "/pruebas/listado2";
    }
    
    @GetMapping("/listado3")
    public String listado3(Model model){
        var lista = habitacionService.getHabitaciones(false);
        model.addAttribute("productos", lista);
        
        return "/pruebas/listado3";
    }    
}
