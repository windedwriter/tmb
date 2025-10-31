package com.example.tmb;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);



        EditText etPeso = findViewById(R.id.etPeso);
        EditText etAltura = findViewById(R.id.etAltura);


        Button btnCalcular = findViewById(R.id.btnCalcular);
        TextView tvResultado = findViewById(R.id.tvResultado);


        btnCalcular.setOnClickListener(v -> {


            double peso = Double.parseDouble(etPeso.getText().toString());
            double altura = Double.parseDouble(etAltura.getText().toString());


            double Imc = BmrCalculator.calcularTMB( peso, altura);

            tvResultado.setText(String.format("IMC: %.2f", Imc));
        });
    }
}
