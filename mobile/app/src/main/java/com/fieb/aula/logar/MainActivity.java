package com.fieb.aula.logar;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button buttonIrParaUsuario = findViewById(R.id.buttonIrParaUsuario);
        if (buttonIrParaUsuario != null) {
            buttonIrParaUsuario.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, Usuario.class);
                startActivity(intent);
            });
        } else {
            Log.e("MainActivity", "Button buttonIrParaUsuario not found");
        }
    }

}
