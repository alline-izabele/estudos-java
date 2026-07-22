package com.example.exercicioNota.repository;

import com.example.exercicioNota.model.Animal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnimalRepository extends JpaRepository <Animal, Integer>{
}
