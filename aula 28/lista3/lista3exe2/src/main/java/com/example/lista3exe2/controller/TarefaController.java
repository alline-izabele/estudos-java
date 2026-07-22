package com.example.lista3exe2.controller;

import com.example.lista3exe2.model.Tarefa;
import com.example.lista3exe2.respository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/apiTarefa")
public class TarefaController {
    @Autowired
    TarefaRepository tarefaRepo;

    @GetMapping("/tarefas")
    public List<Tarefa> listarTarefas(){
        return tarefaRepo.findAll();
    }

    @PostMapping("/cadastrarTarefas")
    public List<Tarefa> cadastrarTarefa(@RequestBody Tarefa tf){
        tarefaRepo.save(tf);
        return listarTarefas();
    }

    @GetMapping("/buscarPorId")
    public List<Tarefa> buscarPorId(@PathVariable("cod") int cod){
        return tarefaRepo.findByCod(cod);
    }

    @GetMapping("/buscarPorFunc")
    public List<Tarefa> buscarPorFunc(@PathVariable("funcionario") String funcionario){
        return tarefaRepo.findByFuncionario(funcionario);
    }

    @GetMapping("/buscarPorNome")
    public List<Tarefa> buscarPorNome(@PathVariable("nome") String nome){
        return tarefaRepo.findByNome(nome);
    }
    
}
