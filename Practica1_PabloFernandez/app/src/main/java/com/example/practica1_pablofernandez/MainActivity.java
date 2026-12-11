package com.example.practica1_pablofernandez;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.CalendarContract;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

// Un único listener para los cinco botones
public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnEmail).setOnClickListener(this);
        findViewById(R.id.btnLlamar).setOnClickListener(this);
        findViewById(R.id.btnCompartir).setOnClickListener(this);
        findViewById(R.id.btnEvento).setOnClickListener(this);
        findViewById(R.id.btnActionView).setOnClickListener(this);
        String confirmacion = getIntent().getStringExtra("confirmacion");
        if (confirmacion != null) {
            ((TextView) findViewById(R.id.tvMensaje)).setText(confirmacion);
        }
    }

    @Override
    public void onClick(View view) {
        int id = view.getId();

        if (id == R.id.btnEmail) {
            startActivity(new Intent(this, EmailActivity.class));
        } else if (id == R.id.btnLlamar) {
            startActivity(new Intent(Intent.ACTION_DIAL, Uri.parse(getString(R.string.telefono_llamar))));
        } else if (id == R.id.btnCompartir) {
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_TEXT, getString(R.string.texto_compartir));
            startActivity(Intent.createChooser(intent, getString(R.string.titulo_selector)));

        } else if (id == R.id.btnEvento) {
            long inicio = System.currentTimeMillis() + 24 * 60 * 60 * 1000;
            Intent intent = new Intent(Intent.ACTION_INSERT);
            intent.setData(CalendarContract.Events.CONTENT_URI);
            intent.putExtra(CalendarContract.Events.TITLE, getString(R.string.evento_titulo));
            intent.putExtra(CalendarContract.Events.EVENT_LOCATION, getString(R.string.evento_ubicacion));
            intent.putExtra(CalendarContract.EXTRA_EVENT_BEGIN_TIME, inicio);
            intent.putExtra(CalendarContract.EXTRA_EVENT_END_TIME, inicio + 60 * 60 * 1000);
            startActivity(intent);

        } else if (id == R.id.btnActionView) {
            startActivity(new Intent(this, ActionViewActivity.class));
        }
    }
}