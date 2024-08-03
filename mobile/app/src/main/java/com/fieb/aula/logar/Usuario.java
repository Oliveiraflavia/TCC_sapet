package com.fieb.aula.logar;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Usuario extends AppCompatActivity {

    private static final String TAG = "UsuarioActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        final EditText editTextEmail = findViewById(R.id.email);
        final EditText editTextSenha = findViewById(R.id.senha);
        Button buttonLogin = findViewById(R.id.codigo);
        TextView textViewEsqueciSenha = findViewById(R.id.esqueciasenha);

        buttonLogin.setOnClickListener(v -> {
            String email = editTextEmail.getText().toString().trim();
            String senha = editTextSenha.getText().toString().trim();

            Log.d(TAG, "Login button clicked. Email: " + email);

            if (isLoginValid(email, senha)) {
                Log.i(TAG, "Login successful.");
                Toast.makeText(Usuario.this, "Login bem-sucedido", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(Usuario.this, Home.class));
                finish();
            } else {
                Log.w(TAG, "Login failed. Email: " + email);
                Toast.makeText(Usuario.this, "Login falhou. Por favor, verifique suas credenciais.", Toast.LENGTH_SHORT).show();
            }
        });

        textViewEsqueciSenha.setOnClickListener(v -> {
            Log.d(TAG, "Esqueci a Senha clicked.");

            Intent intent = new Intent(Usuario.this, Senha.class);
            startActivity(intent);
        });
    }

    private boolean isLoginValid(String email, String senha) {
        // Verifica se o email e a senha correspondem aos valores esperados
        return email.equals("exemplo@email.com") && senha.equals("senha123");
    }
}
