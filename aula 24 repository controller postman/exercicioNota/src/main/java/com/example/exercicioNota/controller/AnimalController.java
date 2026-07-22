package com.example.exercicioNota.controller;

import com.example.exercicioNota.model.Animal;
import com.example.exercicioNota.repository.AnimalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/apiAnimal")
public class AnimalController {
    @Autowired
    AnimalRepository animalRepo;

    @GetMapping("/todos")
    public List<Animal> listarAnimais(){
        return animalRepo.findAll();
    }
}
