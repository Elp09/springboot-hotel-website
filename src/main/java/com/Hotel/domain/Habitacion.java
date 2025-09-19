package com.Hotel.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.List;
import lombok.Data;

@Data
@Entity
@Table(name = "habitacion")
public class Habitacion implements Serializable {

    private static final long serialVersionUID = 1l;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idHabitacion;
  
    private int maxPersonas;
    private int numeroCamas;
    private boolean tieneTerraza;
    private boolean tieneCocina;
    private boolean tieneHamaca;
    private boolean tieneVentilador;
    private boolean tieneAireAcondicionado;
    private boolean tieneRefrigerador;
    private boolean tieneAguaCaliente;
    private String rutaImagen1;
    private String rutaImagen2;
    private String rutaImagen3;

    private boolean disponible;
    private double precioBajo;
    private double precioMedio;
    private double precioAlto;


//    @OneToMany
//    @JoinColumn(name= "id_categoria",updatable = false)
//    private List<Producto> productos;
}
