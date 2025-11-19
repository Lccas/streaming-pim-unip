package com.streamingpim.android.models;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class Usuario {
    @SerializedName(value = "Id", alternate = {"id"})
    private int id;
    
    @SerializedName(value = "Nome", alternate = {"nome"})
    private String nome;
    
    @SerializedName(value = "Email", alternate = {"email"})
    private String email;
    
    @SerializedName(value = "Senha", alternate = {"senha"})
    private String senha;
    
    @SerializedName(value = "Playlists", alternate = {"playlists"})
    private List<Playlist> playlists;

    public Usuario() {
        this.playlists = new ArrayList<>();
    }

    public Usuario(int id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.playlists = new ArrayList<>();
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Playlist> getPlaylists() {
        return playlists;
    }

    public void setPlaylists(List<Playlist> playlists) {
        this.playlists = playlists;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}

