package com.streamingpim.android.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import com.streamingpim.android.R;
import com.streamingpim.android.api.ApiClient;
import com.streamingpim.android.api.ApiService;
import com.streamingpim.android.models.Playlist;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CriarPlaylistDialog extends DialogFragment {
    private EditText editNome;
    private Button btnSalvar;
    private ApiService apiService;
    private int usuarioId = 1; // ID do usuário atual

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NORMAL, R.style.DialogTheme);
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_criar_playlist, container, false);
        
        editNome = view.findViewById(R.id.edit_nome_playlist);
        btnSalvar = view.findViewById(R.id.btn_salvar_playlist);
        
        apiService = ApiClient.getApiService();
        
        btnSalvar.setOnClickListener(v -> criarPlaylist());
        
        return view;
    }

    private void criarPlaylist() {
        String nome = editNome.getText().toString().trim();
        
        if (nome.isEmpty()) {
            Toast.makeText(getContext(), "Digite um nome para a playlist", Toast.LENGTH_SHORT).show();
            return;
        }
        
        Playlist playlist = new Playlist();
        playlist.setNome(nome);
        playlist.setUsuarioId(usuarioId);
        
        apiService.createPlaylist(playlist).enqueue(new Callback<Playlist>() {
            @Override
            public void onResponse(Call<Playlist> call, Response<Playlist> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(getContext(), "Playlist criada com sucesso!", Toast.LENGTH_SHORT).show();
                    dismiss();
                    if (getParentFragmentManager() != null) {
                        getParentFragmentManager().setFragmentResult("refresh_playlists", new Bundle());
                    }
                } else {
                    Toast.makeText(getContext(), "Erro ao criar playlist", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Playlist> call, Throwable t) {
                Toast.makeText(getContext(), "Erro de conexão: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}

