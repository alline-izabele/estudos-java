package com.example.exercicioNota.repository;

import com.example.exercicioNota.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}
