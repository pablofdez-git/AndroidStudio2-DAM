package com.example.ejemplorecycleview;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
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

        //referencia del recyclerView
        recyclerView = findViewById(R.id.rvPanel);

        //datos del recycler
        ArrayList<Datos> lista = new ArrayList<>();
        lista.add(new Datos("Juan", R.drawable.miguelangel));
        lista.add(new Datos("Lucas", R.drawable.rembrant));
        lista.add(new Datos("Mateo", R.drawable.rafael));
        lista.add(new Datos("Marcos", R.drawable.renoir));
        lista.add(new Datos("Jesus", R.drawable.velazquez));
        lista.add(new Datos("Juan", R.drawable.miguelangel));
        lista.add(new Datos("Lucas", R.drawable.rembrant));
        lista.add(new Datos("Mateo", R.drawable.rafael));
        lista.add(new Datos("Marcos", R.drawable.renoir));
        lista.add(new Datos("Jesus", R.drawable.velazquez));
        lista.add(new Datos("Juan", R.drawable.miguelangel));
        lista.add(new Datos("Lucas", R.drawable.rembrant));
        lista.add(new Datos("Mateo", R.drawable.rafael));
        lista.add(new Datos("Marcos", R.drawable.renoir));
        lista.add(new Datos("Jesus", R.drawable.velazquez));



        //como colocar los items en el recycler
        //1. Linnearlayout
        //LinearLayoutManager layoutManager = new LinearLayoutManager(MainActivity.this);
        //recyclerView.setLayoutManager(layoutManager);

        //2. GridLayout
        //GridLayoutManager grid = new GridLayoutManager(MainActivity.this, 2);
        //recyclerView.setLayoutManager(grid);

        //3. staggered
        StaggeredGridLayoutManager stage = new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(stage);

        adaptador= new Adaptador(lista, MainActivity.this);
        recyclerView.setAdapter(adaptador);

    }
}