package com.example.exercicio_aula8.repository;

import com.example.exercicio_aula8.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository <Livro, Integer>{

}
