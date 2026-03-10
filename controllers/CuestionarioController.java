package edu.utvt.evaluacion.controllers;

import edu.utvt.evaluacion.data.entities.Cuestionario;
import edu.utvt.evaluacion.services.CuestionarioService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cuestionarios")
public class CuestionarioController {

    @Autowired
    private CuestionarioService service;

    @PostMapping
    public Cuestionario guardar(@RequestBody Cuestionario cuestionario){
        return service.guardar(cuestionario);
    }

    @GetMapping
    public List<Cuestionario> listar(){
        return service.listar();
    }
}