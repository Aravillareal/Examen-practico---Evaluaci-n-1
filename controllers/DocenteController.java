package edu.utvt.evaluacion.controllers;

import edu.utvt.evaluacion.data.entities.Docente;
import edu.utvt.evaluacion.services.DocenteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/docentes")
public class DocenteController {

    @Autowired
    private DocenteService service;

    @PostMapping
    public Docente guardar(@RequestBody Docente docente){
        return service.guardar(docente);
    }

    @GetMapping
    public List<Docente> listar(){
        return service.listar();
    }
}