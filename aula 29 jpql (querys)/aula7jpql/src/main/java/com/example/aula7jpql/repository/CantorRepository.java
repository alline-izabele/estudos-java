package com.example.aula7jpql.repository;

import com.example.aula7jpql.model.Cantor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CantorRepository extends JpaRepository<Cantor, Integer> {
    @Query("SELECT c FROM Cantor c WHERE c.nome LIKE %?1%")
    public List<Cantor> findByParteNome(String parte);

    @Query("SELECT c FROM Cantor c WHERE c.idade < ?1")
    public List<Cantor> findByIdadeMenorQue(int idade);

    @Query("SELECT c FROM Cantor c WHERE c.generoMusical LIKE ?1%")
    public List<Cantor> findByGeneroMusical(String genero);
}
