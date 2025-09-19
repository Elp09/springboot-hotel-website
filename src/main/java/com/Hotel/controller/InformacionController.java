package com.Hotel.controller;

import com.Hotel.domain.Informacion;
import com.Hotel.services.InformacionService;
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
@RequestMapping("/informacion")
public class InformacionController {

    @GetMapping("/actividades")
    public String mostrarActividades(Model model) {
        // Retorna el nombre de la vista Thymeleaf (ubicacion.html)
        var lista = informacionService.getInformaciones(false);
        model.addAttribute("informaciones", lista);
        model.addAttribute("totalInformaciones", lista.size());
        return "/informacion/actividades";
    }
    
    @GetMapping("/ubicacion")
    public String mostrarUbicacion(Model model) {
        // Retorna el nombre de la vista Thymeleaf (ubicacion.html)
        var lista = informacionService.getInformaciones(false);
        model.addAttribute("informaciones", lista);
        model.addAttribute("totalInformaciones", lista.size());
        return "/informacion/ubicacion";
    }

    @Autowired
    private InformacionService informacionService;

    @Autowired
    private FirebaseStorageServiceImpl firebaseStorageService;

    @PostMapping("/guardar")
    public String informacionGuardar(Informacion informacion,
            @RequestParam("imagenFile") MultipartFile imagenFile) {
        if (!imagenFile.isEmpty()) {
            informacionService.save(informacion);
            informacion.setRutaImagen(
                    firebaseStorageService.cargaImagen(
                            imagenFile,
                            "informacion",
                            informacion.getIdInformacion()));
        }
        informacionService.save(informacion);
        if(informacion.getIdInformacion()>=7){
            return "redirect:/informacion/ubicacion";
        }else{
            return "redirect:/informacion/actividades";
        }
        
    }

    @GetMapping("/modifica/{idInformacion}")
    public String informacionModificar(Informacion informacion, Model model) {
        informacion = informacionService.getInformacion(informacion);
        model.addAttribute("informacion", informacion);
        return "/informacion/modifica";
    }

}
