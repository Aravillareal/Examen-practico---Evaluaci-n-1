package edu.utvt.evaluacion.controllers;

import edu.utvt.evaluacion.data.entities.Estudiante;
import edu.utvt.evaluacion.service.EstudianteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estudiantes")
public class EstudianteController {

    @Autowired
    private EstudianteService service;

    @PostMapping
    public Estudiante guardar(@RequestBody Estudiante estudiante){
        return service.guardar(estudiante);
    }

    @GetMapping
    public List<Estudiante> listar(){
        return service.listar();
    }
}