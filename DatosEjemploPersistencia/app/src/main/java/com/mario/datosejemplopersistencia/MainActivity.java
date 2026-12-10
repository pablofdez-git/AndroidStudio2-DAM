package com.mario.datosejemplopersistencia;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    Button btnSeleccionado, btnGuardar, btnRecuperar;
    EditText etNombre, etPrecio, etCategoria, etBuscarNombre;
    ImageView ivImagen, ivRecuperada;
    Bitmap bitmapSeleccionado;

    private final ActivityResultLauncher<Intent> selectorImagenLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                // Comprobamos que el usuario seleccionó una imagen y no canceló la acción
                if (result.getResultCode() == RESULT_OK && result.getData() != null){
                    // Obtenemos que el usuario selection na imagen y no canceló la acción
                    Uri imagenUri = result.getData().getData();
                    try {
                        // Convertimos la URI en un objeto Bitmap para mostrarlo y guardarlo luego como BLOB
                        // getContentResolver es capaz de acceder a las imágenes de tu galería sin problema de permisos
                        bitmapSeleccionado = MediaStore.Images.Media.getBitmap(
                                this.getContentResolver(), imagenUri);
                        ivImagen.setImageBitmap(bitmapSeleccionado);
                    } catch (IOException e){
                        Toast.makeText(this, "Error al cargar la imagen", Toast.LENGTH_SHORT).show();
                    }
                }
            });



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

        btnSeleccionado = findViewById(R.id.btnSeleccionarImagen);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnRecuperar = findViewById(R.id.btnRecuperar);

        etNombre = findViewById(R.id.etNombre);
        etPrecio = findViewById(R.id.etPrecio);
        etCategoria = findViewById(R.id.etCategoria);
        etBuscarNombre = findViewById(R.id.etBuscarNombre);

        ivImagen = findViewById(R.id.ivImagen);
        ivRecuperada = findViewById(R.id.ivRecuperada);


        CategoriaDAO catDAO = new CategoriaDAO(MainActivity.this);
        ProductoDAO prodDAO = new ProductoDAO(MainActivity.this);
/*
        long id = catDAO.insertar(new Categoria("Pasta"));
        Log.i("SQLITE", "Insertado -> ID: "+ id);
        prodDAO.insertar((new Producto("Penne", 2.4, (int) id, null)));
*/
        btnSeleccionado.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                abrirGaleria ();
            }
        });

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 1. Validamos que los datos no son nulos
                String nombreProd = etNombre.getText().toString().trim();
                String precioProdS = etPrecio.getText().toString().trim();

                String nombreCat = etCategoria.getText().toString().trim();
                double precioProdD = 0;

                if (precioProdS != null) {
                    try {
                        precioProdD = Double.parseDouble(precioProdS);
                    } catch (NumberFormatException e) {
                        throw new RuntimeException(e);
                    }

                }

                if (!nombreProd.isEmpty() || !nombreCat.isEmpty() || !precioProdS.isEmpty()) {
                    // 2. Comprobar si existe la categoria
                    long id = catDAO.obtenerID(nombreCat);
                    // 3. Hacer el insert en producto
                    Producto prod = new Producto(nombreProd, precioProdD, (int) id, bitmapSeleccionado);
                    long idProd = prodDAO.insertar(prod);

                    if (idProd == -1){
                        Toast.makeText(MainActivity.this, "Producto no guardado", Toast.LENGTH_LONG).show();
                    } else {
                        Toast.makeText(MainActivity.this, "Producto guardado", Toast.LENGTH_LONG).show();
                    }

                }
            }
        });


        btnRecuperar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombreBuscar = etBuscarNombre.getText().toString().trim();
                Bitmap bitmap;

                if (nombreBuscar != null){
                    bitmap = prodDAO.obtenerImagen(nombreBuscar);

                    if (bitmap != null) {
                        ivRecuperada.setImageBitmap(bitmap);
                    }
                }
            }
        });

    }

    private void abrirGaleria () {
        Intent intent = new Intent(Intent.ACTION_PICK);
        // Filtramos por tipo MIME para que solo se muestren imágenes
        intent.setType("image/");
        // lanzamos la petición; la respuesta llegará al callback de selectorImagenLaunch
        selectorImagenLauncher.launch(intent);
    }

}