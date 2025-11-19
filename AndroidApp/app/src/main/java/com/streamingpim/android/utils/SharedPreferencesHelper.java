package com.streamingpim.android.utils;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.streamingpim.android.models.Usuario;

public class SharedPreferencesHelper {
    private static final String PREFS_NAME = "StreamingPIM_Prefs";
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_USER_NAME = "user_name";
    private static final String KEY_USER_EMAIL = "user_email";
    private static final String KEY_TOKEN = "token";
    private static final String KEY_IS_LOGGED_IN = "is_logged_in";

    private SharedPreferences prefs;
    private SharedPreferences.Editor editor;
    private Gson gson;

    public SharedPreferencesHelper(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        editor = prefs.edit();
        gson = new Gson();
    }

    public void saveUser(Usuario usuario, String token) {
        editor.putInt(KEY_USER_ID, usuario.getId());
        editor.putString(KEY_USER_NAME, usuario.getNome());
        editor.putString(KEY_USER_EMAIL, usuario.getEmail());
        editor.putString(KEY_TOKEN, token);
        editor.putBoolean(KEY_IS_LOGGED_IN, true);
        editor.apply();
    }

    public Usuario getCurrentUser() {
        if (!isLoggedIn()) {
            return null;
        }
        
        Usuario usuario = new Usuario();
        usuario.setId(prefs.getInt(KEY_USER_ID, -1));
        usuario.setNome(prefs.getString(KEY_USER_NAME, ""));
        usuario.setEmail(prefs.getString(KEY_USER_EMAIL, ""));
        return usuario;
    }

    public String getToken() {
        return prefs.getString(KEY_TOKEN, "");
    }

    public boolean isLoggedIn() {
        return prefs.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    public void logout() {
        editor.clear();
        editor.apply();
    }

    public int getUserId() {
        return prefs.getInt(KEY_USER_ID, -1);
    }
}

