package com.example.practicafruteria;

import android.os.Bundle;
import android.widget.GridView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    GridView gvLista;
    List<Producto> listaProductos;
    Adaptador adaptador;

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
        gvLista = findViewById(R.id.gvLista);

        //datos de las frutas
        listaProductos = new ArrayList<>();
        listaProductos.add(new Producto("Manzana", 1.99, android.R.drawable.ic_menu_gallery));
        listaProductos.add(new Producto("Plátano", 1.45, android.R.drawable.ic_menu_gallery));
        listaProductos.add(new Producto("Naranja", 1.20, android.R.drawable.ic_menu_gallery));
        listaProductos.add(new Producto("Fresa", 3.50, android.R.drawable.ic_menu_gallery));
        listaProductos.add(new Producto("Uva", 2.80, android.R.drawable.ic_menu_gallery));
        listaProductos.add(new Producto("Sandía", 0.99, android.R.drawable.ic_menu_gallery));

        //adaptador
        adaptador = new Adaptador(MainActivity.this, listaProductos);
        gvLista.setAdapter(adaptador);
    }
}