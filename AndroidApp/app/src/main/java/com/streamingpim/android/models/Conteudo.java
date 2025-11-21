package com.streamingpim.android.models;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class Conteudo {
    @SerializedName(value = "Id", alternate = {"id"})
    private int id;
    
    @SerializedName(value = "Titulo", alternate = {"titulo"})
    private String titulo;
    
    @SerializedName(value = "Tipo", alternate = {"tipo"})
    private String tipo;
    
    @SerializedName(value = "CriadorId", alternate = {"criadorId"})
    private int criadorId;
    
    @SerializedName(value = "Criador", alternate = {"criador"})
    private Criador criador;
    
    @SerializedName(value = "VideoUrl", alternate = {"videoUrl"})
    private String videoUrl;
    
    @SerializedName(value = "Items", alternate = {"items"})
    private List<ItemPlaylist> items;

    public Conteudo() {
        this.items = new ArrayList<>();
    }

    public Conteudo(int id, String titulo, String tipo, int criadorId) {
        this.id = id;
        this.titulo = titulo;
        this.tipo = tipo;
        this.criadorId = criadorId;
        this.items = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getCriadorId() {
        return criadorId;
    }

    public void setCriadorId(int criadorId) {
        this.criadorId = criadorId;
    }

    public Criador getCriador() {
        return criador;
    }

    public void setCriador(Criador criador) {
        this.criador = criador;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    public List<ItemPlaylist> getItems() {
        return items;
    }

    public void setItems(List<ItemPlaylist> items) {
        this.items = items;
    }
}

