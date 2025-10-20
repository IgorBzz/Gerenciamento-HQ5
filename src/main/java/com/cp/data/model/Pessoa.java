package com.cp.data.model;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;

import static jakarta.persistence.CascadeType.ALL;

/**
 * @author utfpr
 */
@Entity
@Data
public class Pessoa implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Refatoração (com auxilio de ia porque estava muito dificil para a gente proff): Alterado para IDENTITY para IDs inteiros.
    private int id;
    private String nome;
    private String email; // Alteração : Adicionado campo de email.

    @ManyToOne(fetch = FetchType.LAZY,cascade = ALL, optional = true)
    @JoinColumn(name = "cidade")
    private Cidade cidade;

    // Refatoração : Introduzir Construtor (Introduce Constructor).
    // Adicionar um construtor que inicializa os campos principais, tornando a criação de objetos mais robusta e legível.
    public Pessoa(String nome, String email, Cidade cidade) { // Alteração: Construtor atualizado para incluir email.
        this.email = email;
        this.nome = nome;
        this.cidade = cidade;
    }

    public Pessoa() {} // Construtor padrão necessário para JPA

}
