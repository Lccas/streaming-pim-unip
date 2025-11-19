package com.streamingpim.android.utils;

public class ApiConfig {
    // Classe utilitária para configurar a URL da API
    // Para emulador: http://10.0.2.2:5000/
    // Para dispositivo físico: http://SEU_IP_LOCAL:5000/
    public static final String BASE_URL = "http://10.0.2.2:5000/";
    
    public static void setBaseUrl(String url) {
        // Método para alterar a URL em tempo de execução se necessário
    }
}

