package com.streamingpim.android.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.streamingpim.android.R;
import com.streamingpim.android.adapters.ConteudoAdapter;
import com.streamingpim.android.api.ApiClient;
import com.streamingpim.android.api.ApiService;
import com.streamingpim.android.models.Conteudo;
import com.streamingpim.android.models.ItemPlaylist;
import com.streamingpim.android.models.Playlist;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import java.util.ArrayList;
import java.util.List;

public class DetalhesPlaylistFragment extends Fragment {
    private static final String ARG_PLAYLIST_ID = "playlist_id";
    
    private TextView textNomePlaylist;
    private TextView textItemCount;
    private RecyclerView recyclerView;
    private Button btnVoltar;
    private ConteudoAdapter adapter;
    private List<Conteudo> conteudosList;
    private ApiService apiService;
    private int playlistId;
    private Playlist playlist;

    public static DetalhesPlaylistFragment newInstance(int playlistId) {
        DetalhesPlaylistFragment fragment = new DetalhesPlaylistFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_PLAYLIST_ID, playlistId);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_detalhes_playlist, container, false);
        
        if (getContext() == null || getArguments() == null) {
            return root;
        }
        
        playlistId = getArguments().getInt(ARG_PLAYLIST_ID, 0);
        
        textNomePlaylist = root.findViewById(R.id.text_nome_playlist_detalhe);
        textItemCount = root.findViewById(R.id.text_item_count_detalhe);
        recyclerView = root.findViewById(R.id.recycler_view_conteudos_playlist);
        btnVoltar = root.findViewById(R.id.btn_voltar_playlist);
        
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            conteudosList = new ArrayList<>();
            adapter = new ConteudoAdapter(conteudosList, getContext());
            adapter.setOnConteudoClickListener(conteudo -> {
                abrirDetalhesConteudo(conteudo.getId());
            });
            recyclerView.setAdapter(adapter);
        }
        
        if (btnVoltar != null) {
            btnVoltar.setOnClickListener(v -> {
                if (getActivity() != null && getActivity().getSupportFragmentManager() != null) {
                    getActivity().getSupportFragmentManager().popBackStack();
                }
            });
        }
        
        apiService = ApiClient.getApiService();
        carregarDetalhes();
        
        return root;
    }

    private void carregarDetalhes() {
        if (getContext() == null || apiService == null || playlistId == 0) {
            return;
        }
        
        apiService.getPlaylistById(playlistId).enqueue(new Callback<Playlist>() {
            @Override
            public void onResponse(Call<Playlist> call, Response<Playlist> response) {
                if (getContext() == null) return;
                
                if (response.isSuccessful() && response.body() != null) {
                    playlist = response.body();
                    exibirDetalhes();
                } else {
                    Toast.makeText(getContext(), "Erro ao carregar playlist", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Playlist> call, Throwable t) {
                if (getContext() != null) {
                    String errorMsg = t.getMessage();
                    if (errorMsg == null) errorMsg = "Erro desconhecido";
                    Toast.makeText(getContext(), "Erro de conexão: " + errorMsg, Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void exibirDetalhes() {
        if (playlist == null || textNomePlaylist == null) return;
        
        textNomePlaylist.setText(playlist.getNome());
        
        conteudosList.clear();
        
        if (playlist.getItems() != null && !playlist.getItems().isEmpty()) {
            for (ItemPlaylist item : playlist.getItems()) {
                if (item.getConteudo() != null) {
                    conteudosList.add(item.getConteudo());
                }
            }
            
            if (textItemCount != null) {
                textItemCount.setText(conteudosList.size() + " itens");
            }
        } else {
            if (textItemCount != null) {
                textItemCount.setText("0 itens");
            }
        }
        
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    private void abrirDetalhesConteudo(int conteudoId) {
        if (getActivity() != null && getActivity().getSupportFragmentManager() != null) {
            DetalhesConteudoFragment fragment = DetalhesConteudoFragment.newInstance(conteudoId);
            getActivity().getSupportFragmentManager().beginTransaction()
                    .replace(R.id.nav_host_fragment, fragment)
                    .addToBackStack("detalhes_conteudo")
                    .commit();
        }
    }
}

