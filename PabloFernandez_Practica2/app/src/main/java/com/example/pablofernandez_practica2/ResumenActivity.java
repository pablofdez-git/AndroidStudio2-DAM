package com.example.pablofernandez_practica2;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResumenActivity extends AppCompatActivity {

    TextView tvDesglose, tvTotal;
    ToggleButton tbEntrega;
    ImageButton ibInfo;
    Button btnPagar;
    double subtotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_resumen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Referencias
        tvDesglose = findViewById(R.id.tvDesglose);
        tvTotal = findViewById(R.id.tvTotal);
        tbEntrega = findViewById(R.id.tbEntrega);
        ibInfo = findViewById(R.id.ibInfo);
        btnPagar = findViewById(R.id.btnPagar);

        // Recoger los datos de la Ventana 2
        Intent intent = getIntent();
        String masa = intent.getStringExtra("masa");
        String tamano = intent.getStringExtra("tamano");
        boolean queso = intent.getBooleanExtra("queso", false);
        boolean bacon = intent.getBooleanExtra("bacon", false);
        int cantidad = intent.getIntExtra("cantidad", 1);
        subtotal = intent.getDoubleExtra("subtotal", 0);

        String textoQueso = "No";
        if (queso) {
            textoQueso = "Sí (+1.50€)";
        }
        String textoBacon = "No";
        if (bacon) {
            textoBacon = "Sí (+1.50€)";
        }

        // Montar el desglose
        tvDesglose.setText("DESGLOSE DEL PEDIDO:\n\n"
                + "• Masa: " + masa + "\n"
                + "• Tamaño: " + tamano + "\n"
                + "• Extra Queso: " + textoQueso + "\n"
                + "• Extra Bacon: " + textoBacon + "\n"
                + "• Cantidad: " + cantidad + " pizza(s)\n"
                + "-------------------------------\n"
                + "Subtotal: " + String.format("%.2f", subtotal) + " €");

        tvTotal.setText("Total a Pagar: " + String.format("%.2f", subtotal) + " €");

        // Escuchador del ToggleButton: suma 2€ si es a domicilio
        tbEntrega.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                double total = subtotal;
                if (isChecked) {
                    total = subtotal + 2;
                }
                tvTotal.setText("Total a Pagar: " + String.format("%.2f", total) + " €");
            }
        });

        // ImageButton: abre la web en el navegador (intent implícito)
        ibInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentWeb = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"));
                startActivity(intentWeb);
            }
        });

        // Botón: va a la Ventana 4
        btnPagar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentPago = new Intent(ResumenActivity.this, PagoActivity.class);
                startActivity(intentPago);
            }
        });

        // Animación del ImageButton al abrir
        Animation animInfo = AnimationUtils.loadAnimation(this, R.anim.info_combinada);
        ibInfo.startAnimation(animInfo);
    }
}