package com.tc.aula2005.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.ArrayList;
import java.util.List;

public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    Long id;
    String nome;
    double preco;

    List<Produto> listadeProdutos = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public List<Produto> getListadeProdutos() {
        return listadeProdutos;
    }

    public void setListadeProdutos(List<Produto> listadeProdutos) {
        this.listadeProdutos = listadeProdutos;
    }
}
