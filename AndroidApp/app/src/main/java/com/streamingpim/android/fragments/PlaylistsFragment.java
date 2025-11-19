package com.streamingpim.android.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.streamingpim.android.R;
import com.streamingpim.android.adapters.PlaylistAdapter;
import com.streamingpim.android.api.ApiClient;
import com.streamingpim.android.api.ApiService;
import com.streamingpim.android.models.Playlist;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import java.util.ArrayList;
import java.util.List;

public class PlaylistsFragment extends Fragment {
    private RecyclerView recyclerView;
    private PlaylistAdapter adapter;
    private List<Playlist> playlistsList;
    private ApiService apiService;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_playlists, container, false);
        
        if (getContext() == null) {
            return root;
        }
        
        recyclerView = root.findViewById(R.id.recycler_view_playlists);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            
            playlistsList = new ArrayList<>();
            adapter = new PlaylistAdapter(playlistsList, getContext());
            adapter.setOnPlaylistClickListener(playlist -> {
                abrirDetalhesPlaylist(playlist.getId());
            });
            recyclerView.setAdapter(adapter);
        }
        
        FloatingActionButton fab = root.findViewById(R.id.fab_add_playlist);
        if (fab != null) {
            fab.setOnClickListener(v -> {
                if (getParentFragmentManager() != null) {
                    CriarPlaylistDialog dialog = new CriarPlaylistDialog();
                    dialog.show(getParentFragmentManager(), "CriarPlaylist");
                }
            });
        }
        
        apiService = ApiClient.getApiService();
        carregarPlaylists();
        
        if (getParentFragmentManager() != null) {
            getParentFragmentManager().setFragmentResultListener("refresh_playlists", this, (requestKey, result) -> {
                carregarPlaylists();
            });
        }
        
        return root;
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
                    playlistsList.clear();
                    playlistsList.addAll(response.body());
                    if (adapter != null) {
                        adapter.notifyDataSetChanged();
                    }
                } else {
                    Toast.makeText(getContext(), "Erro ao carregar playlists", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Playlist>> call, Throwable t) {
                if (getContext() != null) {
                    String errorMsg = t.getMessage();
                    if (errorMsg == null) errorMsg = "Erro desconhecido";
                    Toast.makeText(getContext(), "Erro de conexão: " + errorMsg, Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    public void atualizarLista() {
        carregarPlaylists();
    }

    private void abrirDetalhesPlaylist(int playlistId) {
        if (getActivity() != null && getActivity().getSupportFragmentManager() != null) {
            DetalhesPlaylistFragment fragment = DetalhesPlaylistFragment.newInstance(playlistId);
            getActivity().getSupportFragmentManager().beginTransaction()
                    .replace(R.id.nav_host_fragment, fragment)
                    .addToBackStack("detalhes_playlist")
                    .commit();
        }
    }
}

