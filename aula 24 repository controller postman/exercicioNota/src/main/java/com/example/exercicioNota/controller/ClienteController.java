package com.example.exercicioNota.controller;

import com.example.exercicioNota.model.Cliente;
import com.example.exercicioNota.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequestMapping("/apiCliente")
public class ClienteController {
    @Autowired
    ClienteRepository clienteRepo;

    @GetMapping("/todos")
    public List<Cliente> listarClientes(){
        return clienteRepo.findAll();
    }

}
