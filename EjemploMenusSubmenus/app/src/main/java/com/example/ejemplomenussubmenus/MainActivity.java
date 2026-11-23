package com.example.ejemplomenussubmenus;

import android.os.Bundle;
import android.util.Log;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.content.ContextCompat;

import androidx.appcompat.widget.Toolbar;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Toolbar barrasuperior;

    EditText texto;
    TextView tvTexto;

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

        barrasuperior = findViewById(R.id.toolbar);
        texto = findViewById(R.id.editTextText);
        tvTexto = findViewById(R.id.tvTexto);

        //menu superior
        //asociamos el XML del menu a la toolbar
        setSupportActionBar(barrasuperior);

        //menu contextual
        //se asocia a un elemento en concreto
        registerForContextMenu(texto);


    }//fuera del onCreate

    //crear e inflar el menu superior
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    //desde este metodo controlamos los items seleccionados del menu superior/principal
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemSeleccionado = item.getItemId();
        
        if (itemSeleccionado == R.id.caso1) {
            Log.i("MENU", "primer elemento pulsado");
            return true;
        } else if (itemSeleccionado == R.id.caso2) {
            Log.i("MENU", "segundo elemento pulsado");
            return true;
        } else if (itemSeleccionado == R.id.caso3) {
            Log.i("MENU", "tercer elemento pulsado");
            return true;
        } else if (itemSeleccionado == R.id.OpcionA) {
            Log.i("MENU", "submenú opción A pulsada");
            return true;
        } else if (itemSeleccionado == R.id.OpcionB) {
            Log.i("MENU", "submenú opción B pulsada");
            return true;
        }
        
        return super.onOptionsItemSelected(item);
    }

    //inflamos y creamos el menu contextual

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        getMenuInflater().inflate(R.menu.menu2, menu);
        super.onCreateContextMenu(menu, v, menuInfo);
    }

    //para gestionar las opciones del menu contextual
    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item){
        String respuesta = texto.getText().toString();
        int itemSeleccionado = item.getItemId();
        
        if (itemSeleccionado == R.id.itMayus) {
            tvTexto.setText(respuesta.toUpperCase());
        } else if (itemSeleccionado == R.id.itMinus) {
            tvTexto.setText(respuesta.toLowerCase());
        } else if (itemSeleccionado == R.id.itColor) {
            tvTexto.setText(respuesta);
            tvTexto.setTextColor(ContextCompat.getColor(this, R.color.red));
        }
        
        return super.onContextItemSelected(item);
    }
}