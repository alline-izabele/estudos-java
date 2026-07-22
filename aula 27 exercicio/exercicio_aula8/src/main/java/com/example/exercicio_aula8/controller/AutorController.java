package com.example.exercicio_aula8.controller;

import com.example.exercicio_aula8.model.Autor;
import com.example.exercicio_aula8.repository.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/apiAutor")
public class AutorController {

    @Autowired // puxa as dependencias da repository 
    AutorRepository autorRepo;

    @GetMapping("/todos")
    public List<Autor> listarAutores(){
        return autorRepo.findAll();
    }

    @PostMapping("/inserir")
    public List<Autor> inserirAutor(@RequestBody Autor au){
        autorRepo.save(au);
        return listarAutores();
    }

    @GetMapping("/buscarCodAutor/{cod}")
    public Optional<Autor> buscarCodAutor(@PathVariable("cod") int cod){
        return autorRepo.findById(cod);
    }

    @DeleteMapping("/deletarAutor/{cod}")
    public void deletarAutorCod(@PathVariable("cod") int cod){
        autorRepo.deleteById(cod);
    }
}
