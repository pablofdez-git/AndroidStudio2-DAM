package com.example.ejemplopersistencia;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class MainActivity extends AppCompatActivity {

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

        //llamada al DAO y a los metodos necesarios
        //instanciamos la llamada al DAO
        UsuarioDAO usuarioDAO = new UsuarioDAO(MainActivity.this);

        long id = usuarioDAO.insertar((new Usuario("Elena")));
        Log.i("SQLITTE", "Insertado -> ID: "+id);

        List<Usuario> lista = usuarioDAO.obtenerTodos();
        for(Usuario u : lista){
            Log.i("SQLITTE", "Usuario -> id: "+u.getId()+"Nombre: "+u.getNombre());
        }

    }
}