package com.fieb.aula.logar;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class Home extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        findViewById(R.id.ini).setOnClickListener(this::onIniClick);
        findViewById(R.id.sair2).setOnClickListener(this::onSairClick);
        findViewById(R.id.age).setOnClickListener(this::onAgeClick);
    }

    public void onIniClick(View view) {
    }

    public void onSairClick(View view) {
        startActivity(new Intent(this, Usuario.class));
        finish();
    }

    public void onAgeClick(View view) {
        startActivity(new Intent(this, Agendamento.class));
    }
}
