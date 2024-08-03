package com.fieb.aula.logar;

import static org.junit.Assert.assertEquals;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Instrumented test, which will execute on an Android device.
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
@RunWith(AndroidJUnit4.class)
public class ExampleInstrumentedTest {

    @Test
    public void useAppContext() {
        // Context of the app under test.
        Context appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        assertEquals("com.fieb.aula.logar", appContext.getPackageName());
    }

    public static class Usuario extends AppCompatActivity {

        private EditText editTextUsername, editTextPassword;
        private Button buttonLogin; // Botão de login na tela de Usuario

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_login);

            editTextUsername = findViewById(R.id.email); // Corrigido para corresponder ao ID do EditText no layout
            editTextPassword = findViewById(R.id.senha);
            buttonLogin = findViewById(R.id.codigo); // Corrigido para corresponder ao ID do botão no layout

            buttonLogin.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String username = editTextUsername.getText().toString().trim();
                    String password = editTextPassword.getText().toString().trim();

                    // Simulação de verificação de login
                    if (username.equals("usuario") && password.equals("senha")) {
                        // Login bem-sucedido
                        Toast.makeText(Usuario.this, "Login bem-sucedido", Toast.LENGTH_SHORT).show();
                        // Aqui você pode iniciar a próxima atividade, por exemplo:
                        // startActivity(new Intent(Usuario.this, HomeActivity.class));
                    } else {
                        // Login falhou
                        Toast.makeText(Usuario.this, "Login falhou. Por favor, verifique suas credenciais.", Toast.LENGTH_SHORT).show();
                    }
                }
            });
        }
    }
}
