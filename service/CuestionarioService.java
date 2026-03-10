package edu.utvt.evaluacion.service;

import edu.utvt.evaluacion.data.entities.Cuestionario;
import java.util.List;

public interface CuestionarioService {

    Cuestionario guardar(Cuestionario cuestionario);

    List<Cuestionario> listar();

}