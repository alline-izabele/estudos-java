package com.example.lista3exe1.repository;

import com.example.lista3exe1.model.ordemServico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ordemServicoRepository extends JpaRepository<ordemServico, Integer> {
    public List<ordemServico> findByStatusOrdem(String statusOrdem);

    public List<ordemServico> findByNomeCliente(String nomeCliente);
}
