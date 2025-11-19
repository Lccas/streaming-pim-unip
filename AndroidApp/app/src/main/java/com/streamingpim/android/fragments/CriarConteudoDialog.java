package com.streamingpim.android.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import com.streamingpim.android.R;
import com.streamingpim.android.api.ApiClient;
import com.streamingpim.android.api.ApiService;
import com.streamingpim.android.models.Conteudo;
import com.streamingpim.android.models.Criador;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import java.util.ArrayList;
import java.util.List;

public class CriarConteudoDialog extends DialogFragment {
    private EditText editTitulo;
    private EditText editTipo;
    private EditText editVideoUrl;
    private Spinner spinnerCriadores;
    private Button btnSalvar;
    private Button btnCancelar;
    private ApiService apiService;
    private List<Criador> criadores;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NORMAL, R.style.DialogTheme);
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_criar_conteudo, container, false);
        
        editTitulo = view.findViewById(R.id.edit_titulo_conteudo);
        editTipo = view.findViewById(R.id.edit_tipo_conteudo);
        editVideoUrl = view.findViewById(R.id.edit_video_url);
        spinnerCriadores = view.findViewById(R.id.spinner_criadores);
        btnSalvar = view.findViewById(R.id.btn_salvar_conteudo);
        btnCancelar = view.findViewById(R.id.btn_cancelar_conteudo);
        
        criadores = new ArrayList<>();
        apiService = ApiClient.getApiService();
        
        if (btnCancelar != null) {
            btnCancelar.setOnClickListener(v -> dismiss());
        }
        
        if (btnSalvar != null) {
            btnSalvar.setOnClickListener(v -> criarConteudo());
        }
        
        carregarCriadores();
        
        return view;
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
                    criadores.clear();
                    criadores.addAll(response.body());
                    
                    if (criadores.isEmpty()) {
                        Toast.makeText(getContext(), "Crie um criador primeiro!", Toast.LENGTH_SHORT).show();
                        dismiss();
                        return;
                    }
                    
                    atualizarSpinner();
                } else {
                    Toast.makeText(getContext(), "Erro ao carregar criadores", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Criador>> call, Throwable t) {
                if (getContext() != null) {
                    Toast.makeText(getContext(), "Erro de conexão", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void atualizarSpinner() {
        if (getContext() == null || spinnerCriadores == null) return;
        
        List<String> nomesCriadores = new ArrayList<>();
        for (Criador c : criadores) {
            nomesCriadores.add(c.getNome());
        }
        
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), 
                R.layout.spinner_item_dark, nomesCriadores);
        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item_dark);
        spinnerCriadores.setAdapter(adapter);
    }

    private void criarConteudo() {
        String titulo = editTitulo.getText().toString().trim();
        String tipo = editTipo.getText().toString().trim();
        
        if (titulo.isEmpty()) {
            Toast.makeText(getContext(), "Digite um título", Toast.LENGTH_SHORT).show();
            return;
        }
        
        if (tipo.isEmpty()) {
            Toast.makeText(getContext(), "Digite um tipo (ex: Série, Filme)", Toast.LENGTH_SHORT).show();
            return;
        }
        
        if (spinnerCriadores == null || criadores.isEmpty()) {
            Toast.makeText(getContext(), "Selecione um criador", Toast.LENGTH_SHORT).show();
            return;
        }
        
        int selectedPosition = spinnerCriadores.getSelectedItemPosition();
        if (selectedPosition < 0 || selectedPosition >= criadores.size()) {
            Toast.makeText(getContext(), "Selecione um criador", Toast.LENGTH_SHORT).show();
            return;
        }
        
        Criador criadorSelecionado = criadores.get(selectedPosition);
        
        String videoUrl = editVideoUrl != null ? editVideoUrl.getText().toString().trim() : "";
        
        Conteudo conteudo = new Conteudo();
        conteudo.setTitulo(titulo);
        conteudo.setTipo(tipo);
        conteudo.setCriadorId(criadorSelecionado.getId());
        conteudo.setVideoUrl(videoUrl);
        
        apiService.createConteudo(conteudo).enqueue(new Callback<Conteudo>() {
            @Override
            public void onResponse(Call<Conteudo> call, Response<Conteudo> response) {
                if (getContext() == null) return;
                
                if (response.isSuccessful()) {
                    Toast.makeText(getContext(), "Conteúdo criado com sucesso!", Toast.LENGTH_SHORT).show();
                    dismiss();
                    if (getParentFragmentManager() != null) {
                        getParentFragmentManager().setFragmentResult("refresh_conteudos", new Bundle());
                    }
                } else {
                    Toast.makeText(getContext(), "Erro ao criar conteúdo", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Conteudo> call, Throwable t) {
                if (getContext() != null) {
                    Toast.makeText(getContext(), "Erro de conexão: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}

