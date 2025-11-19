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
import com.streamingpim.android.adapters.CriadorAdapter;
import com.streamingpim.android.api.ApiClient;
import com.streamingpim.android.api.ApiService;
import com.streamingpim.android.models.Criador;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import java.util.ArrayList;
import java.util.List;

public class CriadoresFragment extends Fragment {
    private RecyclerView recyclerView;
    private CriadorAdapter adapter;
    private List<Criador> criadoresList;
    private ApiService apiService;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_criadores, container, false);
        
        if (getContext() == null) {
            return root;
        }
        
        recyclerView = root.findViewById(R.id.recycler_view_criadores);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            
            criadoresList = new ArrayList<>();
            adapter = new CriadorAdapter(criadoresList, getContext());
            recyclerView.setAdapter(adapter);
        }
        
        FloatingActionButton fab = root.findViewById(R.id.fab_add_criador);
        if (fab != null) {
            fab.setOnClickListener(v -> {
                if (getParentFragmentManager() != null) {
                    CriarCriadorDialog dialog = new CriarCriadorDialog();
                    dialog.show(getParentFragmentManager(), "CriarCriador");
                }
            });
        }
        
        apiService = ApiClient.getApiService();
        carregarCriadores();
        
        if (getParentFragmentManager() != null) {
            getParentFragmentManager().setFragmentResultListener("refresh_criadores", this, (requestKey, result) -> {
                carregarCriadores();
            });
        }
        
        return root;
    }

    private void carregarCriadores() {
        if (getContext() == null || apiService == null) {
            return;
        }
        
        apiService.getAllCriadores().enqueue(new Callback<List<Criador>>() {
            @Override
            public void onResponse(Call<List<Criador>> call, Response<List<Criador>> response) {
                if (getContext() == null) return;
                
                if (response.isSuccessful() && response.body() != null) {
                    criadoresList.clear();
                    criadoresList.addAll(response.body());
                    if (adapter != null) {
                        adapter.notifyDataSetChanged();
                    }
                } else {
                    Toast.makeText(getContext(), "Erro ao carregar criadores", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Criador>> call, Throwable t) {
                if (getContext() != null) {
                    String errorMsg = t.getMessage();
                    if (errorMsg == null) errorMsg = "Erro desconhecido";
                    Toast.makeText(getContext(), "Erro de conexão: " + errorMsg, Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}

