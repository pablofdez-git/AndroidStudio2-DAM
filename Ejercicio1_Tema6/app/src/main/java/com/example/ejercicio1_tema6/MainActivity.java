package com.example.ejercicio1_tema6;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.Toolbar;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Toolbar toolbar;
    Button btnEditar;
    Button btnRecuperar;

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

        toolbar = findViewById(R.id.toolbar);
        btnEditar = findViewById(R.id.btnEditar);
        btnRecuperar = findViewById(R.id.btnRecuperar);
        setSupportActionBar(toolbar);

        cargarPreferencias();
    }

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

    public void onRestart(){
        super.onRestart();
    }

    private void cargarPreferencias() {
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(MainActivity.this);

        String sistemas =preferences.getString("list_sistemas","sist_windows");




    }

}