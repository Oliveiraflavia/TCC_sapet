package com.fieb.aula.logar;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class Agendamento extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agendamento);

        findViewById(R.id.ini2).setOnClickListener(this::onIniClick);
        findViewById(R.id.sair2).setOnClickListener(this::onSairClick);
        findViewById(R.id.age2).setOnClickListener(this::onAgeClick);
    }

    public void onIniClick(View view) {
        startActivity(new Intent(this, Home.class));
        finish();
    }

    public void onSairClick(View view) {
        startActivity(new Intent(this, Usuario.class));
        finish();
    }

    public void onAgeClick(View view) {
        // Ação para o botão de agendar (se necessário)
    }
}