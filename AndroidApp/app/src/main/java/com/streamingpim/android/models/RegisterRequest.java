package com.streamingpim.android.models;

import com.google.gson.annotations.SerializedName;

public class RegisterRequest {
    @SerializedName("Nome")
    private String nome;
    
    @SerializedName("Email")
    private String email;
    
    @SerializedName("Senha")
    private String senha;

    public RegisterRequest() {
    }

    public RegisterRequest(String nome, String email, String senha) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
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

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}

