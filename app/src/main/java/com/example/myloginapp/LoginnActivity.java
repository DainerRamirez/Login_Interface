package com.example.myloginapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONObject;

public class LoginnActivity extends AppCompatActivity {
    private EditText etUsername, etPassword;
    private Button btnLogin;
    private TextView tvGoRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loginn);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvGoRegister = findViewById(R.id.tvGoRegister);

        btnLogin.setOnClickListener(v -> attemptLogin());
        tvGoRegister.setOnClickListener(v -> startActivity(new Intent(LoginnActivity.this, RegisterActivity.class)));
    }

    private void attemptLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences prefs = getSharedPreferences("user_prefs", MODE_PRIVATE);
        String key = "user_" + username;
        if (!prefs.contains(key)) {
            Toast.makeText(this, "Usuario no registrado", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            String json = prefs.getString(key, "");
            JSONObject obj = new JSONObject(json);
            String storedHash = obj.getString("passwordHash");

            // Usamos username como "salt" simple concatenado (mejor que nada para la práctica)
            String attemptHash = Utils.sha256(password + username);

            if (storedHash.equals(attemptHash)) {
                // Login correcto
                Intent i = new Intent(this, MainActivity.class);
                i.putExtra("username", username);
                startActivity(i);
                finish();
            } else {
                Toast.makeText(this, "Contraseña incorrecta", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Error al procesar login", Toast.LENGTH_SHORT).show();
        }
    }
}
