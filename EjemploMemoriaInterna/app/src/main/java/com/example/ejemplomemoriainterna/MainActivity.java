package com.example.ejemplomemoriainterna;
/**
 * En este ejemplo se denomina memoria interna a guardar informacion en la app
 * que no es accesible por el usuario
 * Se encarga de las acciones de la interfaz: reocge la informacion, la muestra, etc.
 */

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.FileNotFoundException;
import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    Button cargar, guardar;
    TextView contenido;
    EditText texto;

    OptionsManager opciones;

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

        cargar = findViewById(R.id.btnCargar);
        guardar = findViewById(R.id.btnGuardar);
        texto = findViewById(R.id.editTextText);
        contenido = findViewById(R.id.textView);

        opciones = new OptionsManager(MainActivity.this);

        //gestionamos el boton guardar
        guardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String dato = texto.getText().toString();
                texto.setText("");
                if(dato != null){
                    try{
                        opciones.guardar("Pruebas.txt", dato);
                    }catch (FileNotFoundException ex){  //al intentar abrir/crear el archivo y el archivo no puede ser creado o abierto
                        throw new RuntimeException(ex);
                    }catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                }

            }
        });



        //gestionamos el boton cargar
        cargar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    String resultado = opciones.leer("Pruebas.txt");
                    contenido.setText(resultado);
                }catch (FileNotFoundException ex){
                    throw new RuntimeException(ex);
                }catch (IOException e) {
                    throw new RuntimeException(e);
                }

            }
        });

    }
}