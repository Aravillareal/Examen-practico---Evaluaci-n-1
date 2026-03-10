package edu.utvt.evaluacion.controllers;

import edu.utvt.evaluacion.data.entities.Pregunta;
import edu.utvt.evaluacion.service.PreguntaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/preguntas")
public class PreguntaController {

    @Autowired
    private PreguntaService service;

    @PostMapping
    public Pregunta guardar(@RequestBody Pregunta pregunta){
        return service.guardar(pregunta);
    }

    @GetMapping
    public List<Pregunta> listar(){
        return service.listar();
    }
}