package com.Hotel.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.List;
import lombok.Data;

@Data //hace que los getters y setters ya esten sin escribirlos
@Entity
@Table(name = "reserva")
public class Reserva implements Serializable {

    private static final long serialVersionUID = 11; //para asignar una numeracion especial

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReserva; //el @Id arriba le dice al programa que esta es la PK, tambien que en la bd es id_cat

    private Long idHabitacion;

    private Long idUsuario;

    private LocalDate fechaInicial;

    private LocalDate fechaFinal;

    private String nombre;
    private String apellido;
    private String correo;
    private String telefono;

    // Atributos relacionados con la tarjeta
    private String nombreTarjeta;   // Nombre del titular de la tarjeta
    private String numeroTarjeta;   // Número de la tarjeta de crédito/débito
    private String fechaVencimiento; // Fecha de vencimiento de la tarjeta (MM/AA)
    private String cvv;

    public Reserva(Long idUSuario) {
        this.idUsuario = idUSuario;
    }

//    @OneToMany
//    @JoinColumn(name="id_reserva", updatable = false)
//    private List<Producto> productos;
    public Reserva() {
    }
}

/*create table reserva (
  id_reserva INT NOT NULL AUTO_INCREMENT,
  descripcion VARCHAR(30) NOT NULL,
  ruta_imagen varchar(1024),
  activo bool,
  PRIMARY KEY (id_reserva))
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4;*/
