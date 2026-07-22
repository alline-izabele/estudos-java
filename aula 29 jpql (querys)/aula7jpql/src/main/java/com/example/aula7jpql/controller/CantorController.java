package com.example.aula7jpql.controller;

import com.example.aula7jpql.model.Cantor;
import com.example.aula7jpql.repository.CantorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/apiCantor")
public class CantorController {
    @Autowired
    private CantorRepository cantRepo;

    @GetMapping("/todos")
    public List<Cantor> buscarTodosCantores(){
        return cantRepo.findAll();
    }

    @GetMapping("/buscarParteNome/{parte}")
    public List<Cantor> buscarPorParteNome(@PathVariable String parte){
        return cantRepo.findByParteNome(parte);
    }

    @GetMapping("/idadeMenor/{idade}")
    public List<Cantor> buscarPorIdadeMenorQue (@PathVariable int idade){
        return cantRepo.findByIdadeMenorQue(idade);
    }

    @GetMapping("/buscarGenero/{genero}")
    public List<Cantor> buscarPorGenero (@PathVariable String genero){
        return cantRepo.findByGeneroMusical(genero);
    }
}
