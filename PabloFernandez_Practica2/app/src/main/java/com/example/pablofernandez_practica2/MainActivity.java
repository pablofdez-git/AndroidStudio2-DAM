package com.example.pablofernandez_practica2;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView tvTitulo;
    EditText etEmail, etPassword;
    AutoCompleteTextView actvCiudad;
    Switch swRecordar;
    Button btnEntrar;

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

        // Referencias
        tvTitulo = findViewById(R.id.tvTitulo);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        actvCiudad = findViewById(R.id.actvCiudad);
        swRecordar = findViewById(R.id.swRecordar);
        btnEntrar = findViewById(R.id.btnEntrar);

        // Adaptador del AutoCompleteTextView
        ArrayAdapter<CharSequence> adaptador = ArrayAdapter.createFromResource(this, R.array.ciudades, android.R.layout.simple_dropdown_item_1line);
        actvCiudad.setAdapter(adaptador);

        // Escuchador del EditText del correo
        etEmail.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                String correo = s.toString();
                if (!correo.contains("@") || !correo.contains(".")) {
                    etEmail.setError("Introduce un correo válido");
                }
            }
        });

        // Escuchador del Switch
        swRecordar.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    Toast.makeText(MainActivity.this, "Dirección guardada", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Escuchador del botón
        btnEntrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (etEmail.length() == 0 || etPassword.length() == 0) {
                    Toast.makeText(MainActivity.this, "Completa los datos de acceso", Toast.LENGTH_SHORT).show();
                } else {
                    Intent intent = new Intent(MainActivity.this, PizzaActivity.class);
                    intent.putExtra("email", etEmail.getText().toString());
                    startActivity(intent);
                }
            }
        });

        // Animaciones
        Animation animTitulo = AnimationUtils.loadAnimation(this, R.anim.titulo_combinada);
        tvTitulo.startAnimation(animTitulo);

        Animation animBoton = AnimationUtils.loadAnimation(this, R.anim.boton_caida);
        btnEntrar.startAnimation(animBoton);
    }
}