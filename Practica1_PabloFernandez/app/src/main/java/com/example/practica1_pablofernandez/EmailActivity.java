package com.example.practica1_pablofernandez;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// Un único listener para los dos botones
public class EmailActivity extends AppCompatActivity implements View.OnClickListener {

    private boolean enviado = false; // true solo si se pulsó "Enviar"

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_email);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        findViewById(R.id.btnEnviar).setOnClickListener(this);
        findViewById(R.id.btnInicio).setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.btnEnviar) {
            String nombre = ((EditText) findViewById(R.id.etNombre)).getText().toString();
            String apellido = ((EditText) findViewById(R.id.etApellido)).getText().toString();
            String motivo = ((EditText) findViewById(R.id.etMotivo)).getText().toString();

            Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:"));
            intent.putExtra(Intent.EXTRA_SUBJECT, nombre + " " + apellido);
            intent.putExtra(Intent.EXTRA_TEXT, motivo);
            enviado = true;
            startActivity(intent);

        } else {
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            if (enviado) {
                intent.putExtra("confirmacion", getString(R.string.email_confirmacion));
            }
            startActivity(intent);
        }
    }
}