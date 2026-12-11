package com.example.practicafruteria;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class Adaptador extends BaseAdapter {

    Context contexto;
    List<Producto> lista;
    LayoutInflater inflate;

    public Adaptador(Context contexto, List<Producto> lista) {
        this.contexto = contexto;
        this.lista = lista;
        inflate = LayoutInflater.from(contexto);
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
        convertView = inflate.inflate(R.layout.estilo, null);

        ImageView imagen = convertView.findViewById(R.id.imageView);
        TextView tvNombre = convertView.findViewById(R.id.tvNombre);
        TextView tvPrecio = convertView.findViewById(R.id.tvPrecio);

        imagen.setImageResource(lista.get(position).getImagen());
        tvNombre.setText(lista.get(position).getNombre());
        tvPrecio.setText(lista.get(position).getPrecio() + " €/kg");

        return convertView;
    }
}