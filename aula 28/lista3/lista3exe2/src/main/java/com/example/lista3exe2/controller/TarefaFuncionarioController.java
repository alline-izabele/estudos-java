package com.example.lista3exe2.controller;

import com.example.lista3exe2.model.Funcionario;
import com.example.lista3exe2.model.Tarefa;
import com.example.lista3exe2.respository.FuncionarioRepository;
import com.example.lista3exe2.respository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/apiTarefaFunc")
public class TarefaFuncionarioController {
    @Autowired
    TarefaRepository tarefaRepo;

    @Autowired
    FuncionarioRepository funcRepo;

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


    @GetMapping("/funcionarios")
    public List<Funcionario> buscarFuncs(){
        return funcRepo.findAll();
    }

    @PostMapping("/cadastrarFuncs")
    public List<Funcionario> cadastrarFuncs(@RequestBody Funcionario fc){
        funcRepo.save(fc);
        return buscarFuncs();
    }

    @DeleteMapping("/deletarFuncs/{cod}")
    public List<Funcionario> deletar(@RequestBody Funcionario fc){
        funcRepo.delete(fc);
        return buscarFuncs();
    }

    @DeleteMapping("/deletarFuncsBody")
    public List<Funcionario> deletarPorId(@PathVariable int cod){
        funcRepo.deleteById(cod);
        return buscarFuncs();
    }

    @PutMapping("/atualizarFuncs")
    public List<Funcionario> atualizar(@RequestBody Funcionario fc){
        funcRepo.save(fc);
        return buscarFuncs();
    }
}
