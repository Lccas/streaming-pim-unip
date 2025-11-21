package com.streamingpim.android.models;

import com.google.gson.annotations.SerializedName;

public class ItemPlaylist {
    @SerializedName(value = "PlaylistId", alternate = {"playlistId"})
    private int playlistId;
    
    @SerializedName(value = "Playlist", alternate = {"playlist"})
    private Playlist playlist;
    
    @SerializedName(value = "ConteudoId", alternate = {"conteudoId"})
    private int conteudoId;
    
    @SerializedName(value = "Conteudo", alternate = {"conteudo"})
    private Conteudo conteudo;

    public ItemPlaylist() {
    }

    public ItemPlaylist(int playlistId, int conteudoId) {
        this.playlistId = playlistId;
        this.conteudoId = conteudoId;
    }

    public int getPlaylistId() {
        return playlistId;
    }

    public void setPlaylistId(int playlistId) {
        this.playlistId = playlistId;
    }

    public Playlist getPlaylist() {
        return playlist;
    }

    public void setPlaylist(Playlist playlist) {
        this.playlist = playlist;
    }

    public int getConteudoId() {
        return conteudoId;
    }

    public void setConteudoId(int conteudoId) {
        this.conteudoId = conteudoId;
    }

    public Conteudo getConteudo() {
        return conteudo;
    }

    public void setConteudo(Conteudo conteudo) {
        this.conteudo = conteudo;
    }
}

