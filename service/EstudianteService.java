package edu.utvt.evalucion.service;

import edu.utvt.evaluacion.data.entities.Estudiante;
import java.util.List;

public interface EstudianteService {

    Estudiante guardar(Estudiante estudiante);

    List<Estudiante> listar();

}