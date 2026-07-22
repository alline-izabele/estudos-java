package com.example.exercicioNota.controller;

import com.example.exercicioNota.model.Veterinario;
import com.example.exercicioNota.repository.VeterinarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/apiVeterinario")
public class VeterinarioController {
    @Autowired
    VeterinarioRepository veterinarioRepo;

    @GetMapping("/todos")
    public List<Veterinario> listarVeterinarios(){
        return veterinarioRepo.findAll();
    }
}
