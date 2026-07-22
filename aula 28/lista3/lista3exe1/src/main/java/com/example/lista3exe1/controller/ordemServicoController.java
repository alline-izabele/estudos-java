package com.example.lista3exe1.controller;

import com.example.lista3exe1.model.ordemServico;
import com.example.lista3exe1.repository.ordemServicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/apiOS")
public class ordemServicoController {
    @Autowired
    ordemServicoRepository OSRepo;

    @GetMapping("/listar")
    public List<ordemServico> listarOS(){
        return OSRepo.findAll();
    }

    @PostMapping("/cadastrar")
    public List<ordemServico> cadastrarOS(@RequestBody ordemServico OS){
        OSRepo.save(OS);
        return listarOS();
    }
    @GetMapping("/buscarID/{cod}")
    public Optional<ordemServico> buscarPorId(@PathVariable("cod") int cod){
        return OSRepo.findById(cod);
    }
    @PutMapping("/atualizar")
    public void alterarStatus(@RequestBody ordemServico OS){
        OSRepo.save(OS);
    }
    @DeleteMapping("/deletar/{cod}")
    public List<ordemServico> deletarPorId(@PathVariable("cod") int cod){
        OSRepo.deleteById(cod);
        return listarOS();
    }

    @GetMapping("/buscarPorStatus/{statusOrdem}")
    public List<ordemServico> findByStatusOrdem(@PathVariable("statusOrdem") String statusOrdem){
        return OSRepo.findByStatusOrdem(statusOrdem);
    }

    @GetMapping("/buscarPorNome/{nomeCliente}")
    public List<ordemServico> findByNomeCliente(@PathVariable("nomeCliente") String nomeCliente){
        return OSRepo.findByNomeCliente(nomeCliente);
    }
}
