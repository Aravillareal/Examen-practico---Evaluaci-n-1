package edu.utvt.evaluacion.data.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cuestionarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cuestionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    private String descripcion;

}
