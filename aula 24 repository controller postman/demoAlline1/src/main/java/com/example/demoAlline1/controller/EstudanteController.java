package com.example.demoAlline1.controller;

import com.example.demoAlline1.model.EstudanteJava;
import com.example.demoAlline1.repository.EstudanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/apiEstudante")
public class EstudanteController {

    @Autowired
    EstudanteRepository estudanteRep;

    @GetMapping("/todos")
    public List<EstudanteJava> listarTodosEstudantes(){
        return estudanteRep.findAll();
    }
}
