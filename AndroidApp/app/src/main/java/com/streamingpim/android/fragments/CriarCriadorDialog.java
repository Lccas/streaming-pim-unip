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
import com.streamingpim.android.models.Criador;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CriarCriadorDialog extends DialogFragment {
    private EditText editNome;
    private Button btnSalvar;
    private Button btnCancelar;
    private ApiService apiService;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NORMAL, R.style.DialogTheme);
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_criar_criador, container, false);
        
        editNome = view.findViewById(R.id.edit_nome_criador);
        btnSalvar = view.findViewById(R.id.btn_salvar_criador);
        btnCancelar = view.findViewById(R.id.btn_cancelar_criador);
        
        apiService = ApiClient.getApiService();
        
        if (btnCancelar != null) {
            btnCancelar.setOnClickListener(v -> dismiss());
        }
        
        if (btnSalvar != null) {
            btnSalvar.setOnClickListener(v -> criarCriador());
        }
        
        return view;
    }

    private void criarCriador() {
        String nome = editNome.getText().toString().trim();
        
        if (nome.isEmpty()) {
            Toast.makeText(getContext(), "Digite um nome para o criador", Toast.LENGTH_SHORT).show();
            return;
        }
        
        Criador criador = new Criador();
        criador.setNome(nome);
        
        apiService.createCriador(criador).enqueue(new Callback<Criador>() {
            @Override
            public void onResponse(Call<Criador> call, Response<Criador> response) {
                if (getContext() == null) return;
                
                if (response.isSuccessful()) {
                    Toast.makeText(getContext(), "Criador criado com sucesso!", Toast.LENGTH_SHORT).show();
                    dismiss();
                    if (getParentFragmentManager() != null) {
                        getParentFragmentManager().setFragmentResult("refresh_criadores", new Bundle());
                    }
                } else {
                    Toast.makeText(getContext(), "Erro ao criar criador", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Criador> call, Throwable t) {
                if (getContext() != null) {
                    Toast.makeText(getContext(), "Erro de conexão: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}

