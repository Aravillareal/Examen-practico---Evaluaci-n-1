package edu.utvt.evaluacion.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.utvt.evaluacion.data.entities.Pregunta;

import java.util.UUID;

public interface PreguntaRepository extends JpaRepository<Pregunta, UUID> {

}