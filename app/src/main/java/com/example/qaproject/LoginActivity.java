package com.example.qaproject;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Tela de Login:
 * - Valida campos (obrigatório, email válido, senha mínima)
 * - "Remember me" salva email no SharedPreferences
 * - No sucesso, navega para HomeActivity
 */
public class LoginActivity extends AppCompatActivity {

    // Chaves do SharedPreferences (usaremos nos testes também)
    public static final String PREFS_NAME = "qa_prefs";
    public static final String KEY_SAVED_EMAIL = "saved_email";

    private EditText etEmail;
    private EditText etPassword;
    private CheckBox cbRemember;
    private TextView tvError;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // "Liga" os IDs do XML nos objetos Java
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        cbRemember = findViewById(R.id.cbRememberMe);
        tvError = findViewById(R.id.tvError);
        Button btnLogin = findViewById(R.id.btnLogin);

        // Prefill do email salvo (se existir)
        prefillSavedEmail();

        // Clique do botão Login
        btnLogin.setOnClickListener(v -> attemptLogin());
    }

    private void prefillSavedEmail() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        String savedEmail = prefs.getString(KEY_SAVED_EMAIL, "");

        // Se tinha email salvo, preenche e marca o checkbox
        if (!savedEmail.isEmpty()) {
            etEmail.setText(savedEmail);
            cbRemember.setChecked(true);
        }
    }

    @SuppressLint("SetTextI18n")
    private void attemptLogin() {
        // .trim() pra evitar espaços no começo/fim
        String email = etEmail.getText().toString().trim();
        String pass = etPassword.getText().toString();

        // Limpa a mensagem de erro anterior
        tvError.setText("");

        // Regras simples (perfeitas pra testes automatizados)
        if (email.isEmpty() || pass.isEmpty()) {
            tvError.setText("Email and password are required");
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tvError.setText("Invalid email");
            return;
        }

        if (pass.length() < 4) {
            tvError.setText("Password must be at least 4 characters");
            return;
        }

        // Persistência do "Remember me"
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        if (cbRemember.isChecked()) {
            editor.putString(KEY_SAVED_EMAIL, email);
        } else {
            editor.remove(KEY_SAVED_EMAIL);
        }
        editor.apply();

        // Navega para Home com o email (pra validar com Espresso)
        Intent intent = new Intent(this, HomeActivity.class);
        intent.putExtra(HomeActivity.EXTRA_EMAIL, email);
        startActivity(intent);
    }
}
