package com.example.exercicio_aula8.controller;

import com.example.exercicio_aula8.model.Livro;
import com.example.exercicio_aula8.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/apiLivro")
public class LivroController {

    @Autowired
    LivroRepository livroRepo;

    @GetMapping("/todos")
    public List<Livro> listarTodosLivros(){
        return livroRepo.findAll();
    }

    @PostMapping("/inserir")
    public List<Livro> inserirLivro(@RequestBody Livro lv){
        livroRepo.save(lv);
        return listarTodosLivros();
    }

    @PutMapping("/alterarLivros")
    public void alterarLivros(@RequestBody Livro lv){
        livroRepo.save(lv);
    }
}
