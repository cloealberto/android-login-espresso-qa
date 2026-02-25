package com.example.qaproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Home:
 * - Mostra "Welcome, <email>"
 * - Logout limpa prefs e volta pro Login
 */
public class HomeActivity extends AppCompatActivity {

    public static final String EXTRA_EMAIL = "extra_email";

    private TextView tvWelcome;
    private Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        tvWelcome = findViewById(R.id.tvWelcome);
        btnLogout = findViewById(R.id.btnLogout);

        String email = getIntent().getStringExtra(EXTRA_EMAIL);
        if (email == null) email = "";

        tvWelcome.setText("Welcome, " + email);

        btnLogout.setOnClickListener(v -> logout());
    }

    private void logout() {
        // Limpa email salvo (pra testarmos que voltou limpo)
        SharedPreferences prefs = getSharedPreferences(LoginActivity.PREFS_NAME, MODE_PRIVATE);
        prefs.edit().remove(LoginActivity.KEY_SAVED_EMAIL).apply();

        // Volta pro Login limpando backstack
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
}
