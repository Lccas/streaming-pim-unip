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
import com.streamingpim.android.models.LoginRequest;
import com.streamingpim.android.utils.SharedPreferencesHelper;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    private TextInputEditText editEmail;
    private TextInputEditText editSenha;
    private TextInputLayout inputLayoutEmail;
    private TextInputLayout inputLayoutSenha;
    private MaterialButton buttonLogin;
    private ProgressBar progressBar;
    private ApiService apiService;
    private SharedPreferencesHelper prefsHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        prefsHelper = new SharedPreferencesHelper(this);
        if (prefsHelper.isLoggedIn()) {
            startMainActivity();
            finish();
            return;
        }

        apiService = ApiClient.getApiService();

        editEmail = findViewById(R.id.edit_email);
        editSenha = findViewById(R.id.edit_senha);
        inputLayoutEmail = findViewById(R.id.input_layout_email);
        inputLayoutSenha = findViewById(R.id.input_layout_senha);
        buttonLogin = findViewById(R.id.button_login);
        progressBar = findViewById(R.id.progress_bar);

        buttonLogin.setOnClickListener(v -> realizarLogin());

        findViewById(R.id.text_register_link).setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }

    private void realizarLogin() {
        String email = editEmail.getText().toString().trim();
        String senha = editSenha.getText().toString().trim();

        boolean isValid = true;
        if (email.isEmpty()) {
            inputLayoutEmail.setError("Email é obrigatório");
            isValid = false;
        } else {
            inputLayoutEmail.setError(null);
        }

        if (senha.isEmpty()) {
            inputLayoutSenha.setError("Senha é obrigatória");
            isValid = false;
        } else {
            inputLayoutSenha.setError(null);
        }

        if (!isValid) {
            return;
        }

        progressBar.setVisibility(View.VISIBLE);
        buttonLogin.setEnabled(false);

        LoginRequest request = new LoginRequest(email, senha);

        Call<AuthResponse> call = apiService.login(request);
        call.enqueue(new Callback<AuthResponse>() {
            @Override
            public void onResponse(Call<AuthResponse> call, Response<AuthResponse> response) {
                progressBar.setVisibility(View.GONE);
                buttonLogin.setEnabled(true);

                if (response.isSuccessful() && response.body() != null) {
                    AuthResponse authResponse = response.body();
                    if (authResponse.isSucesso() && authResponse.getUsuario() != null) {
                        prefsHelper.saveUser(authResponse.getUsuario(), authResponse.getToken());
                        
                        Toast.makeText(LoginActivity.this, "Login realizado com sucesso!", Toast.LENGTH_SHORT).show();
                        startMainActivity();
                        finish();
                    } else {
                        String mensagem = authResponse.getMensagem() != null ? 
                            authResponse.getMensagem() : "Erro ao fazer login";
                        Toast.makeText(LoginActivity.this, mensagem, Toast.LENGTH_LONG).show();
                    }
                } else {
                    String errorMessage = "Email ou senha inválidos";
                    if (response.errorBody() != null) {
                        try {
                            com.google.gson.Gson gson = new com.google.gson.Gson();
                            AuthResponse errorResponse = gson.fromJson(response.errorBody().string(), AuthResponse.class);
                            if (errorResponse != null && errorResponse.getMensagem() != null) {
                                errorMessage = errorResponse.getMensagem();
                            }
                        } catch (Exception e) {
                            errorMessage = "Erro: " + response.code() + " - " + response.message();
                        }
                    }
                    Toast.makeText(LoginActivity.this, errorMessage, Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<AuthResponse> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                buttonLogin.setEnabled(true);
                String errorMsg = "Erro de conexão";
                if (t.getMessage() != null) {
                    if (t.getMessage().contains("Failed to connect")) {
                        errorMsg = "Não foi possível conectar ao servidor.\nVerifique se a API está rodando em http://localhost:5000";
                    } else {
                        errorMsg = "Erro: " + t.getMessage();
                    }
                }
                Toast.makeText(LoginActivity.this, errorMsg, Toast.LENGTH_LONG).show();
                t.printStackTrace();
            }
        });
    }

    private void startMainActivity() {
        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }
}

