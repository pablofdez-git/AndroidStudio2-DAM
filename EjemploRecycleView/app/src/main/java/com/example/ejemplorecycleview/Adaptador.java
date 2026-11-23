package com.example.ejemplorecycleview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
/*
```java
// 1. BUSCAR EL RECYCLERVIEW EN EL XML
recyclerView = findViewById(R.id.rvPanel);


// 2. CREAR LA LISTA Y AÑADIR LOS DATOS
ArrayList<Datos> lista = new ArrayList<>();

lista.add(new Datos("Juan", R.drawable.miguelangel));
lista.add(new Datos("Lucas", R.drawable.rembrant));
lista.add(new Datos("Mateo", R.drawable.rafael));


// 3. ELEGIR CÓMO SE MUESTRAN LOS ELEMENTOS

// Lista vertical
// LinearLayoutManager layout =
//         new LinearLayoutManager(MainActivity.this);
// recyclerView.setLayoutManager(layout);

// Cuadrícula de 2 columnas
// GridLayoutManager grid =
//         new GridLayoutManager(MainActivity.this, 2);
// recyclerView.setLayoutManager(grid);

// Cuadrícula escalonada de 2 columnas
StaggeredGridLayoutManager stage =
        new StaggeredGridLayoutManager(
                2, StaggeredGridLayoutManager.VERTICAL);
recyclerView.setLayoutManager(stage);


// 4. CREAR EL ADAPTADOR
// Le pasamos la lista de datos y el contexto.
adaptador = new Adaptador(lista, MainActivity.this);


// 5. ASIGNAR EL ADAPTADOR AL RECYCLERVIEW
recyclerView.setAdapter(adaptador);
```

 */
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Adaptador extends RecyclerView.Adapter<Adaptador.Holder>{

    //Variables que vamos a utilizar
    ArrayList<Datos> datos;          //la lista de datos que quiero añadir a los items
    Context context;
    LayoutInflater inflater;        //se encarga de cambiar de XML a View

    //Constructor
    public Adaptador(ArrayList<Datos> datos, Context context) {
        this.datos = datos;
        this.context = context;
        this.inflater = LayoutInflater.from(context);
    }

    // Se ejecuta SOLO cuando el RecyclerView genera una fila
    // Solo se crean los que entran en la pantalla, luego se reciclan
    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        //parent: es la referencia del recyclerView
        //viewType: la referencia del elemento que creamos
        View view = inflater.inflate(R.layout.estilo, parent, false);
        //Utilizamos la variable parent para respetar los márgenes que ya tenía el padre
        //false: no se crean automáticamente, sino que esperan a que el recyclerView de la orden

        //guarda las referencias de los componentes graficos
        Adaptador.Holder holder = new Adaptador.Holder(view);

        return holder;
    }

    //Es el metodo que rellena los items con cada uno de los datos de la lista, segun la posición
    // se ejecuta con cada fila nueva o reciclada
    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        //une los datos que queremos setear con los elementos donde van a ir
        Datos d = datos.get(position);
        // se los paso al holder
        holder.bind(d);     //la clase holder es la que setea los datos

    }

    @Override
    public int getItemCount() {
        return datos.size();
    }

    public static class Holder extends RecyclerView.ViewHolder{
        TextView texto;
        ImageView imagen;


        public Holder(@NonNull View itemView) {
            super(itemView);    //le dice a la clase padre que guarde las referencias de cada fila
            // enlazamos con los elementos que aparecen en el estilo
            texto = itemView.findViewById(R.id.textView);
            imagen = itemView.findViewById(R.id.imageView);
        }
        public void bind(Datos d){
            //setear los datos en cada fila
            texto.setText(d.getTexto());
            imagen.setImageResource(d.getImagen());
        }
    }
}
