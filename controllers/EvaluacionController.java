package edu.utvt.evaluacion.controllers;

import edu.utvt.evaluacion.data.entities.Evaluacion;
import edu.utvt.evaluacion.services.EvaluacionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/evaluaciones")
public class EvaluacionController {

    @Autowired
    private EvaluacionService service;

    @PostMapping
    public Evaluacion guardar(@RequestBody Evaluacion evaluacion){
        return service.guardar(evaluacion);
    }

    @GetMapping
    public List<Evaluacion> listar(){
        return service.listar();
    }
}