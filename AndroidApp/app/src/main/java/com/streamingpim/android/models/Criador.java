package com.streamingpim.android.models;

import java.util.ArrayList;
import java.util.List;

public class Criador {
    private int id;
    private String nome;
    private List<Conteudo> conteudos;

    public Criador() {
        this.conteudos = new ArrayList<>();
    }

    public Criador(int id, String nome) {
        this.id = id;
        this.nome = nome;
        this.conteudos = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Conteudo> getConteudos() {
        return conteudos;
    }

    public void setConteudos(List<Conteudo> conteudos) {
        this.conteudos = conteudos;
    }
}

