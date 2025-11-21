package com.streamingpim.android.models;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class Playlist {
    @SerializedName(value = "Id", alternate = {"id"})
    private int id;
    
    @SerializedName(value = "Nome", alternate = {"nome"})
    private String nome;
    
    @SerializedName(value = "UsuarioId", alternate = {"usuarioId"})
    private int usuarioId;
    
    @SerializedName(value = "Usuario", alternate = {"usuario"})
    private Usuario usuario;
    
    @SerializedName(value = "Items", alternate = {"items"})
    private List<ItemPlaylist> items;

    public Playlist() {
        this.items = new ArrayList<>();
    }

    public Playlist(int id, String nome, int usuarioId) {
        this.id = id;
        this.nome = nome;
        this.usuarioId = usuarioId;
        this.items = new ArrayList<>();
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

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public List<ItemPlaylist> getItems() {
        return items;
    }

    public void setItems(List<ItemPlaylist> items) {
        this.items = items;
    }
}

