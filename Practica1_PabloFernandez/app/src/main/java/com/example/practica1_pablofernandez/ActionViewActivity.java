package com.example.practica1_pablofernandez;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class ActionViewActivity extends AppCompatActivity implements View.OnClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_action_view);

        findViewById(R.id.btnMapa).setOnClickListener(this);
        findViewById(R.id.btnWeb).setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        if (view.getId() == R.id.btnMapa) {
            intent.setData(Uri.parse(getString(R.string.uri_mapa)));
        } else {
            intent.setData(Uri.parse(getString(R.string.uri_web)));
        }
        startActivity(intent);
    }
}