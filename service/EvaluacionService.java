package edu.utvt.evaluacion.service;

import edu.utvt.evaluacion.data.entities.Evaluacion;
import java.util.List;

public interface EvaluacionService {

    Evaluacion guardar(Evaluacion evaluacion);

    List<Evaluacion> listar();

}