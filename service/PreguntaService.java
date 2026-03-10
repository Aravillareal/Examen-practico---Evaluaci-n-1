package edu.utvt.evaluacion.service;

import edu.utvt.evaluacion.data.entities.Pregunta;
import java.util.List;

public interface PreguntaService {

    public Pregunta guardar(Pregunta pregunta);

    public List<Pregunta> listar();
}