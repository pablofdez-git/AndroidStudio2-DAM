package com.example.pablofernandez_generarpdf;

import android.Manifest;
import android.content.ContentValues;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

public class MainActivity extends AppCompatActivity {

    //& Componentes visuales de la interfaz de usuario
    EditText nombreUser;
    EditText telefonoUser;
    EditText emailUser;
    EditText direccionUser;
    Button btnCargar;

    //& Código identificador para la solicitud de permiso y variable para guardar datos en espera
    private static final int MY_PERMISSIONS_STORAGE = 1;
    DatosFormulario datosPendientes;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        //& Ajusta el padding para evitar que la interfaz se solape con las barras del sistema (estado/navegación)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //& Vincula las variables Java con los elementos del archivo XML mediante sus IDs
        nombreUser = findViewById(R.id.et_nombre);
        telefonoUser = findViewById(R.id.et_telefono);
        emailUser = findViewById(R.id.et_email);
        direccionUser = findViewById(R.id.et_direccion);
        btnCargar  =findViewById(R.id.btn_generar);

        btnCargar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validar();
            }
        });
    }

    //& Valida que los campos estén completos y gestiona los permisos antes de solicitar la generación del PDF
    private void validar(){
        String nombre = nombreUser.getText().toString().trim();
        String telefono = telefonoUser.getText().toString().trim();
        String email = emailUser.getText().toString().trim();
        String direccion = direccionUser.getText().toString().trim();

        if (nombre.isEmpty() || telefono.isEmpty() || email.isEmpty() || direccion.isEmpty()) {
            Toast.makeText(MainActivity.this, "Los campos tienen que estar completos", Toast.LENGTH_LONG).show();
            return;
        }

        DatosFormulario datos = new DatosFormulario(nombre, email, telefono, direccion);

        //& En Android 9 (API 28) o inferior se requiere permiso WRITE_EXTERNAL_STORAGE. En Android 10+ (API 29+) no es necesario gracias a Scoped Storage.
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q && ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED) {
            datosPendientes = datos; //& Guarda los datos en espera mientras el usuario responde al permiso
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},
                    MY_PERMISSIONS_STORAGE);
        } else {
            generarPdf(datos);
        }
    }

    //& Callback que procesa la respuesta del usuario tras solicitar el permiso de almacenamiento
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == MY_PERMISSIONS_STORAGE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                generarPdf(datosPendientes); //& Si concede el permiso, genera el PDF con los datos guardados
            } else {
                Toast.makeText(this, "Permiso denegado: no se puede guardar el PDF", Toast.LENGTH_LONG).show();
            }
            datosPendientes = null;
        }
    }

    //& Llama a la clase GenerarPdf e informa del resultado al usuario mediante un Toast
    private void generarPdf(DatosFormulario datos) {
        if (GenerarPdf.generarPdf(this, datos)) {
            Toast.makeText(this, "PDF creado en Descargas", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Error al crear el PDF", Toast.LENGTH_SHORT).show();
        }
    }

}
