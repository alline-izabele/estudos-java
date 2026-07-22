package com.example.exerciciodeAula3.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ProjetosEmpresa")
public class ProjetoJava {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cod;

    @Column(length = 100, nullable = false)
    private String descricao;

    @Column
    private int anoInicio;
}
