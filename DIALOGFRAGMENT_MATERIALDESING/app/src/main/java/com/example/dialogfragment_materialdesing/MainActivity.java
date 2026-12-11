package com.example.dialogfragment_materialdesing;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Vincular vistas
        TextView tvEstado = findViewById(R.id.tvEstado);
        Button btnEliminar = findViewById(R.id.btnEliminar);

        // 2. Escuchar resultados con la clave "keyBorrado"
        getSupportFragmentManager().setFragmentResultListener("keyBorrado", this, (key, bundle) -> {
            // 3. Actualizar el texto con el motivo recibido
            tvEstado.setText("Cuenta eliminada. Motivo: " + bundle.getString("motivo"));
        });

        // 4. Al pulsar el botón, mostrar el diálogo
        btnEliminar.setOnClickListener(v ->
                new ConfirmarBorradoDialogFragment().show(getSupportFragmentManager(), "dialogo"));
    }
}