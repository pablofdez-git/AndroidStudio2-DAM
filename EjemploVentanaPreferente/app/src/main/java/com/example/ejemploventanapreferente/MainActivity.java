package com.example.ejemploventanapreferente;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;


import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Toolbar toolbar;
    TextView texto;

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

        //referencias
        toolbar = findViewById(R.id.toolbar);
        texto = findViewById(R.id.tvHolaMundo);
        setSupportActionBar(toolbar);

        //cargamos las preferencias
        cargarPreferencias();

    }

    //metodo para inflar el menu

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.opciones,menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemSeleccionado = item.getItemId();
        //hay que añadir en el manifest la referencia de la ventana
        if(itemSeleccionado==R.id.itPreferencias){
            Intent intent = new Intent(MainActivity.this, CargarPreferencias.class);
            startActivity(intent);
        }

        return super.onOptionsItemSelected(item);
    }

    //vamos a crear un metodo para gestionar las preferencias
    public void onRestart(){
        super.onRestart();
    }

    public void cargarPreferencias(){
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(MainActivity.this);

        boolean negrita = preferences.getBoolean("check_negrita", false);
        Float letra = Float.valueOf(preferences.getString("tamanio_letra", "12"));
        String color = preferences.getString("list_colores","color_rojo");

        texto.setTextSize((letra));

        if(negrita){
            texto.setTypeface(null, Typeface.BOLD);
        }

        if(color.equals("color_rojo")){
            texto.setBackgroundColor(Color.RED);
        }
    }
}


