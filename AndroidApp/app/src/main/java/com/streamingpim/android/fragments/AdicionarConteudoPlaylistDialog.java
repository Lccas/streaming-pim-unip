package com.streamingpim.android.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import com.streamingpim.android.R;
import com.streamingpim.android.api.ApiClient;
import com.streamingpim.android.api.ApiService;
import com.streamingpim.android.models.ItemPlaylist;
import com.streamingpim.android.models.Playlist;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import java.util.ArrayList;
import java.util.List;

public class AdicionarConteudoPlaylistDialog extends DialogFragment {
    private static final String ARG_CONTEUDO_ID = "conteudo_id";
    
    private Spinner spinnerPlaylists;
    private Button btnAdicionar;
    private Button btnCancelar;
    private ApiService apiService;
    private List<Playlist> playlists;
    private int conteudoId;
    private int usuarioId = 1; // ID do usuário atual

    public static AdicionarConteudoPlaylistDialog newInstance(int conteudoId) {
        AdicionarConteudoPlaylistDialog dialog = new AdicionarConteudoPlaylistDialog();
        Bundle args = new Bundle();
        args.putInt(ARG_CONTEUDO_ID, conteudoId);
        dialog.setArguments(args);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NORMAL, R.style.DialogTheme);
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_adicionar_playlist, container, false);
        
        if (getArguments() != null) {
            conteudoId = getArguments().getInt(ARG_CONTEUDO_ID, 0);
        }
        
        spinnerPlaylists = view.findViewById(R.id.spinner_playlists);
        btnAdicionar = view.findViewById(R.id.btn_adicionar);
        btnCancelar = view.findViewById(R.id.btn_cancelar);
        
        playlists = new ArrayList<>();
        apiService = ApiClient.getApiService();
        
        if (btnCancelar != null) {
            btnCancelar.setOnClickListener(v -> dismiss());
        }
        
        if (btnAdicionar != null) {
            btnAdicionar.setOnClickListener(v -> adicionarConteudoPlaylist());
        }
        
        carregarPlaylists();
        
        return view;
    }

    private void carregarPlaylists() {
        if (getContext() == null || apiService == null) {
            return;
        }
        
        apiService.getAllPlaylists().enqueue(new Callback<List<Playlist>>() {
            @Override
            public void onResponse(Call<List<Playlist>> call, Response<List<Playlist>> response) {
                if (getContext() == null) return;
                
                if (response.isSuccessful() && response.body() != null) {
                    playlists.clear();
                    for (Playlist p : response.body()) {
                        if (p.getUsuarioId() == usuarioId) {
                            playlists.add(p);
                        }
                    }
                    
                    if (playlists.isEmpty()) {
                        Toast.makeText(getContext(), "Você não tem playlists. Crie uma primeiro!", Toast.LENGTH_SHORT).show();
                        dismiss();
                        return;
                    }
                    
                    atualizarSpinner();
                } else {
                    Toast.makeText(getContext(), "Erro ao carregar playlists", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Playlist>> call, Throwable t) {
                if (getContext() != null) {
                    Toast.makeText(getContext(), "Erro de conexão", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void atualizarSpinner() {
        if (getContext() == null || spinnerPlaylists == null) return;
        
        List<String> nomesPlaylists = new ArrayList<>();
        for (Playlist p : playlists) {
            nomesPlaylists.add(p.getNome());
        }
        
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), 
                R.layout.spinner_item_dark, nomesPlaylists);
        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item_dark);
        spinnerPlaylists.setAdapter(adapter);
    }

    private void adicionarConteudoPlaylist() {
        if (spinnerPlaylists == null || playlists.isEmpty()) {
            return;
        }
        
        int selectedPosition = spinnerPlaylists.getSelectedItemPosition();
        if (selectedPosition < 0 || selectedPosition >= playlists.size()) {
            Toast.makeText(getContext(), "Selecione uma playlist", Toast.LENGTH_SHORT).show();
            return;
        }
        
        final Playlist playlistSelecionada = playlists.get(selectedPosition);
        
        apiService.getPlaylistById(playlistSelecionada.getId()).enqueue(new Callback<Playlist>() {
            @Override
            public void onResponse(Call<Playlist> call, Response<Playlist> response) {
                if (getContext() == null) return;
                
                if (response.isSuccessful() && response.body() != null) {
                    Playlist playlistCompleta = response.body();
                    
                    if (playlistCompleta.getItems() != null) {
                        for (ItemPlaylist item : playlistCompleta.getItems()) {
                            if (item.getConteudoId() == conteudoId) {
                                Toast.makeText(getContext(), "Este conteúdo já está na playlist!", Toast.LENGTH_SHORT).show();
                                return;
                            }
                        }
                    }
                    
                    if (playlistCompleta.getItems() == null) {
                        playlistCompleta.setItems(new ArrayList<>());
                    }
                    
                    ItemPlaylist novoItem = new ItemPlaylist();
                    novoItem.setPlaylistId(playlistCompleta.getId());
                    novoItem.setConteudoId(conteudoId);
                    
                    playlistCompleta.getItems().add(novoItem);
                    
                    atualizarPlaylist(playlistCompleta);
                } else {
                    Toast.makeText(getContext(), "Erro ao carregar playlist", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Playlist> call, Throwable t) {
                if (getContext() != null) {
                    Toast.makeText(getContext(), "Erro de conexão", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void atualizarPlaylist(Playlist playlist) {
        apiService.updatePlaylist(playlist.getId(), playlist).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (getContext() == null) return;
                
                if (response.isSuccessful()) {
                    Toast.makeText(getContext(), "Conteúdo adicionado à playlist!", Toast.LENGTH_SHORT).show();
                    dismiss();
                } else {
                    Toast.makeText(getContext(), "Erro ao adicionar à playlist", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                if (getContext() != null) {
                    Toast.makeText(getContext(), "Erro de conexão", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}

