package com.example.convertertemp;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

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
    }

    public void CalcularCelsius(View view) {
        EditText edGrausC = findViewById(R.id.edGrausC);

        TextView txtRespostaC = findViewById(R.id.txtRespostaC);

        if (
                edGrausC.getText().toString().trim().isEmpty()
        ){
            txtRespostaC.setText("Preencha o campo acima!");
            return;
        }

        double C = Double.parseDouble(edGrausC.getText().toString());

        if (C > 100){
            txtRespostaC.setText("Temperatura invalida!");
            return;
        }

        double F = (C * 1.8) + 32;

        txtRespostaC.setText("A temperatura convertida é: "+ F + "°F");

    }


    public void calcularFa(View view) {
        EditText edGrausF = findViewById(R.id.edGrausF);

        TextView txtRespostaF = findViewById(R.id.txtRespostaF);

        if (
                edGrausF.getText().toString().trim().isEmpty()
        ){
            txtRespostaF.setText("Preencha o campo acima!");
            return;
        }

        double F = Double.parseDouble(edGrausF.getText().toString());

        if (F > 212){
            txtRespostaF.setText("Temperatura invalida!");
            return;
        }

        double C = (F - 32) * 5 / 9;

        DecimalFormat df = new DecimalFormat("0.0");

        txtRespostaF.setText("Temperatura convertida: "+ df.format(C) + "°C");
    }
}