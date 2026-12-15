package com.example.persistencia3;

import android.os.Bundle;
import android.util.Log;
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
                            ivImagen.setImageResource(referencia);          //(R.drawable.velazquez)
                        }else{
                            Toast.makeText(MainActivity.this, "No se ha encontrado la imagen", Toast.LENGTH_SHORT).show();
                        }

                    }
                }
            }
        });
    }
    public void actualizarBBDD(String nombreViejo){
        // A traves del nombre sacamos su ID --> Llamada al DAO obtenerProductoPorNombre
        actualizarBBDD(nombreViejo);
        //String dato = etBuscar.getText().toString().trim();
        if(nombreViejo != null){
            Producto producto = productoDAO.obtenerProductoPorNombre(nombreViejo);
            //procedemos a actualizar --> Llamada al DAO actualizar()
            //valores antes de actualizar
            Log.i("UPDATE", "Antes del update "+ producto.getNombre() +", "+ producto.getImagen());
            //cambiamos uno de los valores a mano
            producto.setNombre("Hola");
            int filas = productoDAO.actualizar(producto);
            String nombreNuevo = producto.getNombre();
            Log.i("UPDATE", "El numero de filas actualizadas ha sido: "+ filas);

            if(filas == 1){
                //Comprobamos que la actualizacion es correcta realizando de nuevo una busqueda --> Llamada al DAO obtenerImagenNombre
                String rutaImagen = productoDAO.obtenerImagenNombre(nombreViejo);
                if(rutaImagen != null){
                    Toast.makeText(this, "Actualizado correctamente", Toast.LENGTH_SHORT).show();
                    Log.i("UPDATE", "Despues del update "+ nombreViejo+ ", "+rutaImagen);
                }
            }else{
                Toast.makeText(MainActivity.this, "No se ha podido actualizar el producto", Toast.LENGTH_SHORT).show();
            }
        }

    }
}