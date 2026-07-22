package com.example.lista3exe2.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tarefa_funcionario_java")
public class Tarefa {
    @Id
    private int cod;

    @Column
    private String nome;

    @Column
    private String funcionario;

    @Column
    private int prazo_dias;

    public int getCod() {
        return cod;
    }
    public void setCod(int cod) {
        this.cod = cod;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getFuncionario() {
        return funcionario;
    }
    public void setFuncionario(String funcionario) {
        this.funcionario = funcionario;
    }

    public int getPrazo_dias() {
        return prazo_dias;
    }
    public void setPrazo_dias(int prazo_dias) {
        this.prazo_dias = prazo_dias;
    }
}
