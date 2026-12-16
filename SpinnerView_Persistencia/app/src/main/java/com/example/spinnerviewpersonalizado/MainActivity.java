package com.example.spinnerviewpersonalizado;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    Spinner spinner;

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

        spinner =findViewById(R.id.spLista);
        /*
        List <Producto> listaProductos = new ArrayList<>();
        listaProductos.add(new Producto("Manzana", "Fruta roja y verde", 1.20, R.drawable.manzana));
        listaProductos.add(new Producto("Leche", "Entera 1L", 0.95, R.drawable.leche));
        listaProductos.add(new Producto("Pan", "Barra Artesanal", 1.10, R.drawable.pan));
        listaProductos.add(new Producto("Huevos", "Docena camperos", 2.30, R.drawable.huevos));
        listaProductos.add(new Producto("Donut", "Donut rosa", 1.50, R.drawable.donut));
        listaProductos.add(new Producto("Perrito Caliente", "Perrito  ketchup y mostaza", 1.20, R.drawable.perritocaliente));
        listaProductos.add(new Producto("Hamburguesa", "Hamburguesa de queso, lechuga y tomate", 5.20, R.drawable.hamburguesa));

        Adaptador adaptador = new Adaptador(MainActivity.this, listaProductos);
        spinner.setAdapter(adaptador);*/

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                //String elemento = parent.getItemAtPosition(position).toString();

                //Toast.makeText(MainActivity.this, "Opcion seleccionada "+ elemento, Toast.LENGTH_LONG).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }
}