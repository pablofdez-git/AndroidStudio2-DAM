package com.example.pablofernandez_practica2;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.EditorInfo;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.MultiAutoCompleteTextView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PagoActivity extends AppCompatActivity {

    MultiAutoCompleteTextView mactvCupones;
    EditText etNotas;
    RatingBar ratingBar;
    Button btnConfirmar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pago);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Referencias
        mactvCupones = findViewById(R.id.mactvCupones);
        etNotas = findViewById(R.id.etNotas);
        ratingBar = findViewById(R.id.ratingBar);
        btnConfirmar = findViewById(R.id.btnConfirmar);

        // Adaptador del MultiAutoCompleteTextView
        ArrayAdapter<CharSequence> adaptador = ArrayAdapter.createFromResource(this, R.array.cupones, android.R.layout.simple_dropdown_item_1line);
        mactvCupones.setAdapter(adaptador);
        mactvCupones.setTokenizer(new MultiAutoCompleteTextView.CommaTokenizer()); // separa con comas

        // Escuchador del EditText: al pulsar la lupa del teclado
        etNotas.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                    Toast.makeText(PagoActivity.this, "Nota registrada: " + etNotas.getText(), Toast.LENGTH_SHORT).show();
                    return true;
                }
                return false;
            }
        });

        // Botón: mensaje final y vuelta a la Ventana 1
        btnConfirmar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(PagoActivity.this, "¡Pedido realizado con éxito! En camino...", Toast.LENGTH_LONG).show();

                Intent intent = new Intent(PagoActivity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
            }
        });

        // Animación del botón al abrir
        Animation animBoton = AnimationUtils.loadAnimation(this, R.anim.boton_caida);
        btnConfirmar.startAnimation(animBoton);
    }
}