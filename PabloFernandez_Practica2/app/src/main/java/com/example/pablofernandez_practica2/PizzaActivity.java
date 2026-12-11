package com.example.pablofernandez_practica2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PizzaActivity extends AppCompatActivity {

    TextView tvCliente, tvCantidad, tvSubtotal;
    ImageView ivPizza, ivQueso, ivBacon;
    Spinner spMasa;
    RadioGroup rgTamano;
    CheckBox cbQueso, cbBacon;
    SeekBar sbCantidad;
    Button btnContinuar;
    double subtotal = 8;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pizza);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Referencias
        tvCliente = findViewById(R.id.tvCliente);
        tvCantidad = findViewById(R.id.tvCantidad);
        tvSubtotal = findViewById(R.id.tvSubtotal);
        ivPizza = findViewById(R.id.ivPizza);
        ivQueso = findViewById(R.id.ivQueso);
        ivBacon = findViewById(R.id.ivBacon);
        spMasa = findViewById(R.id.spMasa);
        rgTamano = findViewById(R.id.rgTamano);
        cbQueso = findViewById(R.id.cbQueso);
        cbBacon = findViewById(R.id.cbBacon);
        sbCantidad = findViewById(R.id.sbCantidad);
        btnContinuar = findViewById(R.id.btnContinuar);

        // Recoger el correo de la Ventana 1
        String email = getIntent().getStringExtra("email");
        tvCliente.setText("Cliente: " + email);

        // Animación del cliente al abrir
        Animation animAparecer = AnimationUtils.loadAnimation(this, R.anim.aparecer);
        tvCliente.startAnimation(animAparecer);

        // Adaptador del Spinner
        ArrayAdapter<CharSequence> adaptador = ArrayAdapter.createFromResource(this, R.array.masas, android.R.layout.simple_spinner_item);
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spMasa.setAdapter(adaptador);

        // Escuchador del Spinner: cambia la foto y la gira
        spMasa.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) {
                    ivPizza.setImageResource(R.drawable.pizza1);
                } else if (position == 1) {
                    ivPizza.setImageResource(R.drawable.pizza2);
                } else {
                    ivPizza.setImageResource(R.drawable.pizza3);
                }

                Animation animGirar = AnimationUtils.loadAnimation(PizzaActivity.this, R.anim.girar);
                ivPizza.startAnimation(animGirar);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        // Escuchador del RadioGroup
        rgTamano.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
                calcularSubtotal();
            }
        });

        // Escuchador del CheckBox de queso
        cbQueso.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    ivQueso.setVisibility(View.VISIBLE);
                } else {
                    ivQueso.setVisibility(View.GONE);
                }
                calcularSubtotal();
            }
        });

        // Escuchador del CheckBox de bacon
        cbBacon.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    ivBacon.setVisibility(View.VISIBLE);
                } else {
                    ivBacon.setVisibility(View.GONE);
                }
                calcularSubtotal();
            }
        });

        // Escuchador del SeekBar
        sbCantidad.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (progress == 1) {
                    tvCantidad.setText("Cantidad: 1 pizza");
                } else {
                    tvCantidad.setText("Cantidad: " + progress + " pizzas");
                }
                calcularSubtotal();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        // Botón: pasa todos los datos a la Ventana 3
        btnContinuar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                RadioButton rbElegido = findViewById(rgTamano.getCheckedRadioButtonId());

                Intent intent = new Intent(PizzaActivity.this, ResumenActivity.class);
                intent.putExtra("masa", spMasa.getSelectedItem().toString());
                intent.putExtra("tamano", rbElegido.getText().toString());
                intent.putExtra("queso", cbQueso.isChecked());
                intent.putExtra("bacon", cbBacon.isChecked());
                intent.putExtra("cantidad", sbCantidad.getProgress());
                intent.putExtra("subtotal", subtotal);
                startActivity(intent);
            }
        });
    }

    // Calcula el precio: (tamaño + extras) x cantidad
    public void calcularSubtotal() {
        double precio;

        if (rgTamano.getCheckedRadioButtonId() == R.id.rbFamiliar) {
            precio = 12;
        } else {
            precio = 8;
        }
        if (cbQueso.isChecked()) {
            precio = precio + 1.5;
        }
        if (cbBacon.isChecked()) {
            precio = precio + 1.5;
        }
        subtotal = precio * sbCantidad.getProgress();
        tvSubtotal.setText("Subtotal: " + String.format("%.2f", subtotal) + " €");
    }
}