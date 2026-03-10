package edu.utvt.evaluacion.data.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "te_evaluaciones")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Evaluacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // quien evalua
    @ManyToOne
    @JoinColumn(name = "estudiante_id")
    private Estudiante estudiante;

    // a quien evalua
    @ManyToOne
    @JoinColumn(name = "docente_id")
    private Docente docente;

    // respuestas a preguntas (escala 1-5)
    private Integer pregunta1;
    private Integer pregunta2;
    private Integer pregunta3;

    // comentario general
    @Column(length = 500)
    private String comentario;

    // puntaje calculado
    private Double puntajeFinal;
}