package com.example.ejemplogridviewsimple;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;

public class Adaptador extends BaseAdapter {

    //variables que vamos a utilizar
    Context contexto;
    //lista de imagenes que queremos añadir al estilo de los items
    int[] imagenes;

    //Sirve para instanciar cada uno de los XML en los items (convierte el layout de estilo en un View)
    LayoutInflater inflate;

    //constructor
    public Adaptador(Context contexto, int[] imagenes) {
        this.contexto = contexto;
        this.imagenes = imagenes;
        //para poder inflar el layout del estilo en cada item
        inflate = LayoutInflater.from(contexto);
    }

    //Devuelve el numero total de elementos de la lista
    @Override
    public int getCount() {
        return imagenes.length;
    }

    //el objeto concreto de la lista segun la posicion
    //si no lo vamos a usar se puede quedar en null
    @Override
    public Object getItem(int position) {
        return null;
    }

    //el objeto concreto de la lista segun el id
    //si no lo vamos a usar se puede quedar en 0
    @Override
    public long getItemId(int position) {
        return 0;
    }

    /**
     * Construye y devuelve la lista de cosas para cada celda del gridview
     * Se llama una vez por cada elemento de la lista
     * @param position La posicion del elemento de la lista dentro del gridView.
     * @param convertView La vista que se genera por cada elemento aplicando el estilo que queremos.
     *                    No se recicla, se crea una nueva cada vez.
     * @param parent elemento padre al que pertenece la lista
     * @return
     */
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        //añadimos el estilo que queremos a cada uno de las vistas que se va a generar
        convertView = inflate.inflate(R.layout.estilo, null);

        //Necesitamos los elementos que tenemos en el estilo para ir seteando los valores de las imagenes
        ImageView imagen = convertView.findViewById(R.id.imageView);
        imagen.setImageResource(imagenes[position]);

        //devolver la lista de elementos ya configurada
        return convertView;
    }
}
