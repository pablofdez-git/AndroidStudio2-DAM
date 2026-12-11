package com.example.ejemplopreferenciascompartidas;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button eliminar, guardar, recuperar;

    TextView tvEtiqueta;

    SharedPreferencesManager sharedPreferencesManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        eliminar = findViewById(R.id.btnEliminar);
        guardar = findViewById(R.id.btnGuardar);
        recuperar = findViewById(R.id.btnRecuperar);
        tvEtiqueta = findViewById(R.id.tvEtiqueta);

        sharedPreferencesManager = new SharedPreferencesManager(MainActivity.this);
        eliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sharedPreferencesManager.eleminarpreferencias();
            }
        });

        guardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sharedPreferencesManager.guardarPreferencias("UsuarioPablo");
            }
        });

        recuperar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String resultado = sharedPreferencesManager.recuperarPreferencias();
                tvEtiqueta.setText(resultado);
            }
        });

    }
}