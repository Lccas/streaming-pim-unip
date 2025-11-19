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
import com.streamingpim.android.adapters.ConteudoAdapter;
import com.streamingpim.android.api.ApiClient;
import com.streamingpim.android.api.ApiService;
import com.streamingpim.android.models.Conteudo;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import java.util.ArrayList;
import java.util.List;

public class ConteudosFragment extends Fragment {
    private RecyclerView recyclerView;
    private ConteudoAdapter adapter;
    private List<Conteudo> conteudosList;
    private ApiService apiService;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_conteudos, container, false);
        
        if (getContext() == null) {
            return root;
        }
        
        recyclerView = root.findViewById(R.id.recycler_view_conteudos);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            
            conteudosList = new ArrayList<>();
            adapter = new ConteudoAdapter(conteudosList, getContext());
            adapter.setOnConteudoClickListener(conteudo -> {
                abrirDetalhesConteudo(conteudo.getId());
            });
            recyclerView.setAdapter(adapter);
            
            apiService = ApiClient.getApiService();
            carregarConteudos();
        }
        
        FloatingActionButton fab = root.findViewById(R.id.fab_add_conteudo);
        if (fab != null) {
            fab.setOnClickListener(v -> {
                if (getParentFragmentManager() != null) {
                    CriarConteudoDialog dialog = new CriarConteudoDialog();
                    dialog.show(getParentFragmentManager(), "CriarConteudo");
                }
            });
        }
        
        if (getParentFragmentManager() != null) {
            getParentFragmentManager().setFragmentResultListener("refresh_conteudos", this, (requestKey, result) -> {
                carregarConteudos();
            });
        }
        
        return root;
    }

    private void carregarConteudos() {
        if (getContext() == null || apiService == null) {
            return;
        }
        
        apiService.getAllConteudos().enqueue(new Callback<List<Conteudo>>() {
            @Override
            public void onResponse(Call<List<Conteudo>> call, Response<List<Conteudo>> response) {
                if (getContext() == null) return;
                
                if (response.isSuccessful() && response.body() != null) {
                    conteudosList.clear();
                    conteudosList.addAll(response.body());
                    if (adapter != null) {
                        adapter.notifyDataSetChanged();
                    }
                } else {
                    Toast.makeText(getContext(), "Erro ao carregar conteúdos", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Conteudo>> call, Throwable t) {
                if (getContext() != null) {
                    String errorMsg = t.getMessage();
                    if (errorMsg == null) errorMsg = "Erro desconhecido";
                    Toast.makeText(getContext(), "Erro de conexão: " + errorMsg, Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void abrirDetalhesConteudo(int conteudoId) {
        if (getActivity() != null && getActivity().getSupportFragmentManager() != null) {
            DetalhesConteudoFragment fragment = DetalhesConteudoFragment.newInstance(conteudoId);
            getActivity().getSupportFragmentManager().beginTransaction()
                    .replace(R.id.nav_host_fragment, fragment)
                    .addToBackStack("detalhes")
                    .commit();
        }
    }
}

