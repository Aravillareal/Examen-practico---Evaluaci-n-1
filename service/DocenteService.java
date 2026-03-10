package edu.utvt.evaluacion.service;

import edu.utvt.evaluacion.data.entities.Docente;
import java.util.List;

public interface DocenteService {

    Docente guardar(Docente docente);

    List<Docente> listar();

}