package edu.utvt.evaluacion.data.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "te_docentes")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Docente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String materia;

    // Un docente puede recibir muchas evaluaciones
    @OneToMany(mappedBy = "docente")
    private List<Evaluacion> evaluaciones;
}