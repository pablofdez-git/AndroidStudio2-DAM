package com.example.persistencia3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etBuscar;
    private ImageView ivImagen;
    private Button btnRecuperar;

    private ProductoDAO productoDAO;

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

        etBuscar = findViewById(R.id.editTextText);
        ivImagen = findViewById(R.id.imageView);
        Button btnRecuperar = findViewById(R.id.button);

        productoDAO = new ProductoDAO(this);

        btnRecuperar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String dato = etBuscar.getText().toString().trim();

                if(dato != null){
                    String rutaDrawable = productoDAO.obtenerImagenNombre(dato);
                    //velazquez

                    if(rutaDrawable!=null){
                        int referencia = getResources().getIdentifier(rutaDrawable, "drawable", getPackageName());

                        if(referencia!=0){
                            ivImagen.setImageResource(referencia);
                        }else{
                            Toast.makeText(MainActivity.this, "No se ha encontrado la imagen", Toast.LENGTH_SHORT).show();
                        }

                    }
                }
            }
        });

    }
}