package com.example.myapplication;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText txtNumberSigned;
    private Button botonEnviar;
    @SuppressLint("WrongViewCast")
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
        txtNumberSigned = findViewById(R.id.edtNumbSign);
        botonEnviar = findViewById(R.id.btnEnviar);
        botonEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textoNumero = txtNumberSigned.getText().toString().trim();
                if (textoNumero.isEmpty()){
                    Toast.makeText(getApplicationContext(), "Por favor ingresa un numero", Toast.LENGTH_SHORT).show();
                    return;
                }
                try {
                    double numero = Double.parseDouble(textoNumero);
                    if (numero < 0){
                        Toast.makeText(getApplicationContext(), "No se puede sacar raiz de negativo", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    double raiz = Math.sqrt(numero);
                    Toast.makeText(getApplicationContext(), "Raiz cuadrada: "+ raiz, Toast.LENGTH_SHORT).show();
                }catch (NumberFormatException e){
                    Toast.makeText(getApplicationContext(), "Formato invalido", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}