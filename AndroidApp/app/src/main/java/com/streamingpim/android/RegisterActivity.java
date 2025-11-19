package com.streamingpim.android;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.streamingpim.android.api.ApiClient;
import com.streamingpim.android.api.ApiService;
import com.streamingpim.android.models.AuthResponse;
import com.streamingpim.android.models.RegisterRequest;
import com.streamingpim.android.utils.SharedPreferencesHelper;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterActivity extends AppCompatActivity {

    private TextInputEditText editNome;
    private TextInputEditText editEmail;
    private TextInputEditText editSenha;
    private TextInputLayout inputLayoutNome;
    private TextInputLayout inputLayoutEmail;
    private TextInputLayout inputLayoutSenha;
    private MaterialButton buttonRegister;
    private ProgressBar progressBar;
    private ApiService apiService;
    private SharedPreferencesHelper prefsHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        prefsHelper = new SharedPreferencesHelper(this);
        apiService = ApiClient.getApiService();

        editNome = findViewById(R.id.edit_nome);
        editEmail = findViewById(R.id.edit_email);
        editSenha = findViewById(R.id.edit_senha);
        inputLayoutNome = findViewById(R.id.input_layout_nome);
        inputLayoutEmail = findViewById(R.id.input_layout_email);
        inputLayoutSenha = findViewById(R.id.input_layout_senha);
        buttonRegister = findViewById(R.id.button_register);
        progressBar = findViewById(R.id.progress_bar);

        buttonRegister.setOnClickListener(v -> realizarRegistro());

        findViewById(R.id.text_login_link).setOnClickListener(v -> {
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void realizarRegistro() {
        String nome = editNome.getText().toString().trim();
        String email = editEmail.getText().toString().trim();
        String senha = editSenha.getText().toString().trim();

        boolean isValid = true;
        if (nome.isEmpty()) {
            inputLayoutNome.setError("Nome é obrigatório");
            isValid = false;
        } else {
            inputLayoutNome.setError(null);
        }

        if (email.isEmpty()) {
            inputLayoutEmail.setError("Email é obrigatório");
            isValid = false;
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            inputLayoutEmail.setError("Email inválido");
            isValid = false;
        } else {
            inputLayoutEmail.setError(null);
        }

        if (senha.isEmpty()) {
            inputLayoutSenha.setError("Senha é obrigatória");
            isValid = false;
        } else if (senha.length() < 6) {
            inputLayoutSenha.setError("Senha deve ter pelo menos 6 caracteres");
            isValid = false;
        } else {
            inputLayoutSenha.setError(null);
        }

        if (!isValid) {
            return;
        }

        progressBar.setVisibility(View.VISIBLE);
        buttonRegister.setEnabled(false);

        RegisterRequest request = new RegisterRequest(nome, email, senha);

        Call<AuthResponse> call = apiService.register(request);
        call.enqueue(new Callback<AuthResponse>() {
            @Override
            public void onResponse(Call<AuthResponse> call, Response<AuthResponse> response) {
                progressBar.setVisibility(View.GONE);
                buttonRegister.setEnabled(true);

                if (response.isSuccessful() && response.body() != null) {
                    AuthResponse authResponse = response.body();
                    if (authResponse.isSucesso() && authResponse.getUsuario() != null) {
                        prefsHelper.saveUser(authResponse.getUsuario(), authResponse.getToken());
                        
                        Toast.makeText(RegisterActivity.this, "Conta criada com sucesso!", Toast.LENGTH_SHORT).show();
                        startMainActivity();
                        finish();
                    } else {
                        String mensagem = authResponse.getMensagem() != null ? 
                            authResponse.getMensagem() : "Erro ao criar conta";
                        Toast.makeText(RegisterActivity.this, mensagem, Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(RegisterActivity.this, "Erro ao criar conta. Tente novamente.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<AuthResponse> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                buttonRegister.setEnabled(true);
                Toast.makeText(RegisterActivity.this, "Erro de conexão: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void startMainActivity() {
        Intent intent = new Intent(RegisterActivity.this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }
}

