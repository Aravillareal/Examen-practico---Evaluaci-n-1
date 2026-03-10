package edu.utvt.evaluacion.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.utvt.evaluacion.data.entities.Cuestionario;

import java.util.UUID;

public interface CuestionarioRepository extends JpaRepository<Cuestionario, UUID> {

}