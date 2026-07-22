package com.example.exerciciodeAula3.model;

import jakarta.persistence.*;

@Entity
@Table(name="FuncionariosEmpresa")
public class FuncionarioJava {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cod;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(unique = true)
    private String email;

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
