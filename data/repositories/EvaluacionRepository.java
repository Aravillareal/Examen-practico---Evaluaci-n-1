package edu.utvt.evaluacion.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.utvt.evaluacion.data.entities.Evaluacion;

import java.util.UUID;

public interface EvaluacionRepository extends JpaRepository<Evaluacion, UUID> {

}