package com.example.demoAlline1.model;
import jakarta.persistence.*;

@Entity
@Table(name="pet")
public class GatinhoExemplo {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int cod;

    @Column(name="NomePet", length = 100, nullable = false)
    private String nome;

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


}
