package com.example.lista3exe2.respository;

import com.example.lista3exe2.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TarefaRepository extends JpaRepository<Tarefa, Integer> {
    public List<Tarefa> findByCod(int cod);

    public List<Tarefa> findByFuncionario(String funcionario);

    public List<Tarefa> findByNome(String nome);
}
