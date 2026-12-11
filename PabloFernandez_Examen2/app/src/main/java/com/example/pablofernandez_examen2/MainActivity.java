package com.example.pablofernandez_examen2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView cartelera;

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
        cartelera = findViewById(R.id.lv_cartelera);
        ArrayList<Pelicula> listaPeliculas = new ArrayList<>();
        listaPeliculas.add(new Pelicula("Mickey 17", "Bong Joon-ho", "2 h 17 min", 4.5f, R.drawable.pelicula1));
        listaPeliculas.add(new Pelicula("Los juegos del Hambre", "Francis Lawernce", "2 h 38 min", 2.5f, R.drawable.pelicula2));
        listaPeliculas.add(new Pelicula("La bola negra", "Javier Calvo y Javier Ambrossi", "3 h 39 min", 3.5f, R.drawable.pelicula3));
        listaPeliculas.add(new Pelicula("Dead Man’s Wire", "Gus Van Sant", "1 h 45 min", 4.0f, R.drawable.pelicula4));
        listaPeliculas.add(new Pelicula("Ruega por nosotras", "Daniel Monzón", "2 h 16 min", 3.0f, R.drawable.pelicula5));

        //adaptador
        Adaptador adapt = new Adaptador(MainActivity.this, listaPeliculas);
        cartelera.setAdapter(adapt);

        // Escuchador lista
        cartelera.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Pelicula p = (Pelicula) parent.getItemAtPosition(position);
                Intent intent = new Intent(MainActivity.this, Detalles_pelicula.class);
                intent.putExtra("titulo", p.getTitulo());
                intent.putExtra("director", p.getDirector());
                intent.putExtra("duracion", p.getDuracion());
                intent.putExtra("puntuacion", p.getPuntuacion());
                intent.putExtra("imagen", p.getImagen());
                startActivity(intent);
            }
        });

    }
}
