package com.example.pablofernandez_examen2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import java.util.List;

public class Adaptador extends BaseAdapter {

    Context contexto;
    List<Pelicula> lista;
    LayoutInflater inflate;

    public Adaptador(Context contexto, List<Pelicula> lista) {
        this.contexto = contexto;
        this.lista = lista;
        this.inflate = LayoutInflater.from(contexto);
    }

    @Override
    public int getCount() {
        return lista.size();
    }

    @Override
    public Object getItem(int position) {
        return lista.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if(convertView == null) {
            convertView = inflate.inflate(R.layout.estilo_lista, null);
        }

        ImageView imagen = convertView.findViewById(R.id.imageView6);
        TextView tvTitulo = convertView.findViewById(R.id.tv_titulo);
        TextView tvDirector = convertView.findViewById(R.id.tv_director);
        TextView tvDuracion = convertView.findViewById(R.id.tv_duracion);
        RatingBar ratingBar = convertView.findViewById(R.id.rb_valoracion);

        Pelicula p = lista.get(position);

        imagen.setImageResource(p.getImagen());
        tvTitulo.setText(p.getTitulo());
        tvDirector.setText(p.getDirector());
        tvDuracion.setText(p.getDuracion());
        ratingBar.setRating(p.getPuntuacion());

        return convertView;
    }
}
