package com.streamingpim.android.api;

import com.streamingpim.android.models.AuthResponse;
import com.streamingpim.android.models.Conteudo;
import com.streamingpim.android.models.Criador;
import com.streamingpim.android.models.LoginRequest;
import com.streamingpim.android.models.Playlist;
import com.streamingpim.android.models.RegisterRequest;
import com.streamingpim.android.models.Usuario;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface ApiService {
    
    @POST("api/Auth/register")
    Call<AuthResponse> register(@Body RegisterRequest request);
    
    @POST("api/Auth/login")
    Call<AuthResponse> login(@Body LoginRequest request);
    
    @GET("api/Usuarios")
    Call<List<Usuario>> getAllUsuarios();
    
    @GET("api/Usuarios/{id}")
    Call<Usuario> getUsuarioById(@Path("id") int id);
    
    @POST("api/Usuarios")
    Call<Usuario> createUsuario(@Body Usuario usuario);
    
    @PUT("api/Usuarios/{id}")
    Call<Void> updateUsuario(@Path("id") int id, @Body Usuario usuario);
    
    @DELETE("api/Usuarios/{id}")
    Call<Void> deleteUsuario(@Path("id") int id);
    
    @GET("api/Conteudos")
    Call<List<Conteudo>> getAllConteudos();
    
    @GET("api/Conteudos/{id}")
    Call<Conteudo> getConteudoById(@Path("id") int id);
    
    @POST("api/Conteudos")
    Call<Conteudo> createConteudo(@Body Conteudo conteudo);
    
    @PUT("api/Conteudos/{id}")
    Call<Void> updateConteudo(@Path("id") int id, @Body Conteudo conteudo);
    
    @DELETE("api/Conteudos/{id}")
    Call<Void> deleteConteudo(@Path("id") int id);
    
    @GET("api/Playlists")
    Call<List<Playlist>> getAllPlaylists();
    
    @GET("api/Playlists/{id}")
    Call<Playlist> getPlaylistById(@Path("id") int id);
    
    @POST("api/Playlists")
    Call<Playlist> createPlaylist(@Body Playlist playlist);
    
    @PUT("api/Playlists/{id}")
    Call<Void> updatePlaylist(@Path("id") int id, @Body Playlist playlist);
    
    @DELETE("api/Playlists/{id}")
    Call<Void> deletePlaylist(@Path("id") int id);
    
    @GET("api/Criadores")
    Call<List<Criador>> getAllCriadores();
    
    @GET("api/Criadores/{id}")
    Call<Criador> getCriadorById(@Path("id") int id);
    
    @POST("api/Criadores")
    Call<Criador> createCriador(@Body Criador criador);
    
    @PUT("api/Criadores/{id}")
    Call<Void> updateCriador(@Path("id") int id, @Body Criador criador);
    
    @DELETE("api/Criadores/{id}")
    Call<Void> deleteCriador(@Path("id") int id);
}

