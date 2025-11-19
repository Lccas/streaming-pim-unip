package com.streamingpim.android.models;

import com.google.gson.annotations.SerializedName;

public class AuthResponse {
    @SerializedName(value = "Sucesso", alternate = {"sucesso"})
    private boolean sucesso;
    
    @SerializedName(value = "Mensagem", alternate = {"mensagem"})
    private String mensagem;
    
    @SerializedName(value = "Usuario", alternate = {"usuario"})
    private Usuario usuario;
    
    @SerializedName(value = "Token", alternate = {"token"})
    private String token;

    public AuthResponse() {
    }

    public boolean isSucesso() {
        return sucesso;
    }

    public void setSucesso(boolean sucesso) {
        this.sucesso = sucesso;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}

