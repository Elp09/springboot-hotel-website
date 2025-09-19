package com.Hotel.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.Table;
import java.io.Serializable;

import lombok.Data;

@Data //hace que los getters y setters ya esten sin escribirlos
@Entity
@Table(name = "informacion")
public class Informacion implements Serializable {

    private static final long serialVersionUID = 11; //para asignar una numeracion especial

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idInformacion; //el @Id arriba le dice al programa que esta es la PK, tambien que en la bd es id_cat
    private String rutaImagen;
    private String subpagina;

}

/*create table categoria (
  id_categoria INT NOT NULL AUTO_INCREMENT,
  descripcion VARCHAR(30) NOT NULL,
  ruta_imagen varchar(1024),
  activo bool,
  PRIMARY KEY (id_categoria))
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4;*/
