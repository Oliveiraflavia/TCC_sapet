package com.fieb.aula.logar;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;
import java.util.Map;

public class Senha extends AppCompatActivity {
    private static final String TAG = "SenhaActivity";

    // Mapa para simular um banco de dados de usuários
    private Map<String, String> userDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_senha);

        // Inicializar "banco de dados" de usuários
        userDatabase = new HashMap<>();
        userDatabase.put("exemplo@email.com", "senha123"); // Exemplo de usuário registrado

        EditText emailInput = findViewById(R.id.email);
        Button enviarEmailButton = findViewById(R.id.codigo);

        enviarEmailButton.setOnClickListener(v -> {
            String email = emailInput.getText().toString().trim();
            Log.d(TAG, "Button Enviar Código clicked. Email: " + email);

            if (isValidEmail(email)) {
                Log.i(TAG, "Email is valid: " + email);
                recuperarSenha(email);
            } else {
                Log.w(TAG, "Invalid email: " + email);
                Toast.makeText(Senha.this, "Por favor, insira um email válido", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private boolean isValidEmail(String email) {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    private void recuperarSenha(String email) {
        if (userDatabase.containsKey(email)) {
            String senha = userDatabase.get(email);
            enviarEmailRecuperacao(email, senha);
        } else {
            Toast.makeText(Senha.this, "Email não cadastrado.", Toast.LENGTH_SHORT).show();
        }
    }

    private void enviarEmailRecuperacao(String email, String senha) {
        // Aqui você implementaria a lógica para enviar a senha por e-mail.
        // Estamos apenas simulando com um Toast para fins de exemplo.
        Log.i(TAG, "Enviando senha para o email: " + email);
        Toast.makeText(Senha.this, "Sua senha é: " + senha, Toast.LENGTH_LONG).show();
    }
}
