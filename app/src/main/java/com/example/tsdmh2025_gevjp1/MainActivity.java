package com.example.tsdmh2025_gevjp1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText txtnombre;
    private Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtnombre = findViewById(R.id.txtnombre);
        button = findViewById(R.id.button);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                irAPantalla2();
            }
        });
    }

    private void irAPantalla2() {
        String nombre = txtnombre.getText().toString();

        Intent intent = new Intent(this, Pantalla2Activity.class);

        intent.putExtra("NOMBRE_USUARIO", nombre);

        startActivity(intent);
    }
}