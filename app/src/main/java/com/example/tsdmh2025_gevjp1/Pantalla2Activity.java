package com.example.tsdmh2025_gevjp1;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Pantalla2Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pantalla2);

        TextView textViewSaludo = findViewById(R.id.textViewSaludo);

        Bundle extras = getIntent().getExtras();

        if (extras != null) {
            String nombre = extras.getString("NOMBRE_USUARIO", "Invitado");
            textViewSaludo.setText("¡Hola, " + nombre + "!");
        } else {
            textViewSaludo.setText("¡Hola!");
        }
    }
}