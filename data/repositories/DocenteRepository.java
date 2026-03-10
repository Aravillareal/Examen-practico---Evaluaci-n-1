package edu.utvt.evaluacion.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.utvt.evaluacion.data.entities.Docente;

import java.util.UUID;

public interface DocenteRepository extends JpaRepository<Docente, UUID> {

}