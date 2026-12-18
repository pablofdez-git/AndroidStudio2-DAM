package com.example.spinnerviewpersonalizado.adaptadores;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.spinnerviewpersonalizado.R;
import com.example.spinnerviewpersonalizado.modelos.Producto;

import java.util.List;

public class Adaptador extends BaseAdapter {

    Context Contexto;

    List<Producto> listaProductos;

    LayoutInflater inflate;

    public Adaptador(Context contexto, List<Producto> listaProductos) {
        Contexto = contexto;
        inflate =  LayoutInflater.from(contexto);
        this.listaProductos = listaProductos;
    }

    @Override
    public int getCount() {
        return listaProductos.size();
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        /*
        convertView = inflate.inflate(R.layout.estilo_lista,null);
        ImageView imagen = convertView.findViewById(R.id.imageView);
        imagen.setImageResource(listaProductos.get(position).getImagenes());
        TextView tvNombre = convertView.findViewById(R.id.tvNombre);
        tvNombre.setText(listaProductos.get(position).getNombre());
        TextView tvDescripcion = convertView.findViewById(R.id.tvDescripcion);
        tvDescripcion.setText(listaProductos.get(position).getDescripcion());
        TextView tvPrecio = convertView.findViewById(R.id.tvPrecio);
        //tvPrecio.setText listaProductos.get(position).getPrecio());*/
        return convertView;
    }
}
