package com.example.ejemplolistview;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    String [] valores = {"lunes", "martes","miercoles", "jueves", "viernes", "sabado", "domingo"};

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

        //referencia
        listView = findViewById(R.id.lvLista);

        ArrayAdapter<String> adaptador = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, valores);
        listView.setAdapter(adaptador);

        //Escuchador asociado a listView
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                //parent es la referencia a lista de elementos que le pasamos
                //view hace referencia al ListView
                //position es la posicion del elemento seleccionado (Empieza en 0
                //id es la referencia que puede coincidir con la posicion

                String valorSeleccionado = parent.getItemAtPosition(position).toString();
                Toast.makeText(MainActivity.this, "Pulsado elemento de la lista: "+valorSeleccionado, Toast.LENGTH_SHORT).show();
            }
        });
    }
}