package edu.utvt.evaluacion.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.utvt.evaluacion.data.entities.Estudiante;

import java.util.UUID;

public interface EstudianteRepository extends JpaRepository<Estudiante, UUID> {

}