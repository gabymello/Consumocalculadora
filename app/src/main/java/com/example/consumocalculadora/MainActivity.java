package com.example.consumocalculadora;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText edtPotencia = findViewById(R.id.edtPotencia);
        EditText edtPreco = findViewById(R.id.edtPreco);
        EditText edtTempo = findViewById(R.id.edtTempo);
        Button btnCalcular = findViewById(R.id.btnCalcular);
        TextView txtResultado = findViewById(R.id.txtresultado);

        btnCalcular.setOnClickListener(v -> {
            String potenciaStr = edtPotencia.getText().toString();
            String precoStr = edtPreco.getText().toString();
            String tempoStr = edtTempo.getText().toString();

            if (potenciaStr.isEmpty() || precoStr.isEmpty() || tempoStr.isEmpty()) {
                txtResultado.setText("Preencha todos os campos!");
                return;
            }

            try {
                double potencia = Double.parseDouble(potenciaStr);
                double preco = Double.parseDouble(precoStr);
                double tempo = Double.parseDouble(tempoStr);

                double consumo = (potencia * tempo) / 1000;
                double custo = consumo * preco;

                txtResultado.setText(String.format("Consumo: %.3f kWh\nCusto: R$ %.2f", consumo, custo));
            } catch (NumberFormatException e) {
                txtResultado.setText("Digite números válidos!");
            }
        });
    }
}