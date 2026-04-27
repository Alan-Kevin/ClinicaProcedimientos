package com.mx.Clinica.dominio;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "CLINICA")
@Data 
public class Clinica {

    @Id
    @Column(name = "ID_PACIENTE")
    private Integer idPaciente;

    private String nombre;
    private Integer edad;
    private String estudio;
    private String diagnostico;
}