package com.example.lista3exe1.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "ordem_servico")
public class ordemServico {

    @Id
    private int cod;
    @Column
    private String nomeCliente;

    @Column
    private String modeloCarro;

    @Column
    private String servicoSolicitado;

    @Column
    private String statusOrdem;

    public int getCod() {
        return cod;
    }
    public void setCod(int cod) {
        this.cod = cod;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }
    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public String getModeloCarro() {
        return modeloCarro;
    }
    public void setModeloCarro(String modeloCarro) {
        this.modeloCarro = modeloCarro;
    }

    public String getServicoSolicitado() {
        return servicoSolicitado;
    }
    public void setServicoSolicitado(String servicoSolicitado) {
        this.servicoSolicitado = servicoSolicitado;
    }

    public String getStatusOrdem() {
        return statusOrdem;
    }
    public void setStatusOrdem(String statusOrdem) {
        this.statusOrdem = statusOrdem;
    }

}
