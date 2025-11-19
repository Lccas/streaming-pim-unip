package com.streamingpim.android.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.google.android.material.button.MaterialButton;
import com.streamingpim.android.LoginActivity;
import com.streamingpim.android.R;
import com.streamingpim.android.api.ApiClient;
import com.streamingpim.android.api.ApiService;
import com.streamingpim.android.models.Usuario;
import com.streamingpim.android.utils.SharedPreferencesHelper;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PerfilFragment extends Fragment {
    private TextView textNome;
    private TextView textEmail;
    private MaterialButton buttonLogout;
    private ApiService apiService;
    private SharedPreferencesHelper prefsHelper;
    private int usuarioId = 1;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_perfil, container, false);
        
        if (getContext() == null) {
            return root;
        }
        
        prefsHelper = new SharedPreferencesHelper(getContext());
        usuarioId = prefsHelper.getUserId();
        
        textNome = root.findViewById(R.id.text_nome);
        textEmail = root.findViewById(R.id.text_email);
        buttonLogout = root.findViewById(R.id.button_logout);
        
        if (textNome != null && textEmail != null) {
            apiService = ApiClient.getApiService();
            carregarPerfil();
        }
        
        if (prefsHelper.isLoggedIn()) {
            Usuario usuario = prefsHelper.getCurrentUser();
            if (usuario != null) {
                textNome.setText(usuario.getNome());
                textEmail.setText(usuario.getEmail());
            }
        }
        
        if (buttonLogout != null) {
            buttonLogout.setOnClickListener(v -> fazerLogout());
        }
        
        return root;
    }
    
    private void fazerLogout() {
        if (getContext() == null || prefsHelper == null) {
            return;
        }
        
        prefsHelper.logout();
        
        Intent intent = new Intent(getContext(), LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        
        if (getActivity() != null) {
            getActivity().finish();
        }
        
        Toast.makeText(getContext(), "Logout realizado com sucesso!", Toast.LENGTH_SHORT).show();
    }

    private void carregarPerfil() {
        if (getContext() == null || apiService == null || textNome == null || textEmail == null) {
            return;
        }
        
        if (prefsHelper != null && prefsHelper.isLoggedIn()) {
            Usuario usuario = prefsHelper.getCurrentUser();
            if (usuario != null) {
                textNome.setText(usuario.getNome());
                textEmail.setText(usuario.getEmail());
                return;
            }
        }
        
        if (usuarioId > 0) {
            apiService.getUsuarioById(usuarioId).enqueue(new Callback<Usuario>() {
                @Override
                public void onResponse(Call<Usuario> call, Response<Usuario> response) {
                    if (getContext() == null || textNome == null || textEmail == null) return;
                    
                    if (response.isSuccessful() && response.body() != null) {
                        Usuario usuario = response.body();
                        textNome.setText(usuario.getNome());
                        textEmail.setText(usuario.getEmail());
                    } else {
                        Toast.makeText(getContext(), "Erro ao carregar perfil", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<Usuario> call, Throwable t) {
                    if (getContext() != null) {
                        String errorMsg = t.getMessage();
                        if (errorMsg == null) errorMsg = "Erro desconhecido";
                        Toast.makeText(getContext(), "Erro de conexão: " + errorMsg, Toast.LENGTH_SHORT).show();
                    }
                }
            });
        }
    }
}

