package com.example.demoAlline1.repository;

import com.example.demoAlline1.model.EstudanteJava;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EstudanteRepository extends JpaRepository <EstudanteJava, Integer>{
    List<EstudanteJava> findByNome(String nome);

    List<EstudanteJava> findByAltura(double altura);

    List<EstudanteJava> findBySobrenome(String sobrenome);
}
