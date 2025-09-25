package com.android.vinicius.calculodemedia;

import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText nota1, nota2, nota3, nota4, numeroFaltas;
    private Button btnCalcular;
    private TextView resultado;
    private String nome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        initComponents();

        btnCalcular.setOnClickListener(view->{
            validaCampos();
            calculaMedia();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void calculaMedia() {
        double n1 = Double.parseDouble(nota1.getText().toString());
        double n2 = Double.parseDouble(nota2.getText().toString());
        double n3 = Double.parseDouble(nota3.getText().toString());
        double n4 = Double.parseDouble(nota4.getText().toString());
        double falta = Double.parseDouble(numeroFaltas.getText().toString());

        double media = (n1 + n2 + n3 + n4) /4;

        if (media >= 7) {
            if (falta < 20){
                resultado.setTextColor(Color.parseColor("#437845"));
                resultado.setText("Aluno aprovado com media "+ media);

            }else {
                resultado.setTextColor(Color.parseColor("#F44336"));
                resultado.setText("Aluno reprovado por excesso de falta "+ falta);
            }
        } else {
            resultado.setTextColor(Color.parseColor("#F44336"));
            resultado.setText("Aluno reprovado com media "+ media);

        }
    }

    private void validaCampos() {
        if (TextUtils.isEmpty(nota1.getText())){
            //se o campo esta vazio ou com espaço
            nota1.setError("Este Campo Não pode estar vazio!");
        } else if (TextUtils.isEmpty(nota2.getText())){
            nota2.setError("Este Campo Não pode estar vazio!");
        } else if (TextUtils.isEmpty(nota3.getText())){
            nota3.setError("Este Campo Não pode estar vazio!");
        } else if (TextUtils.isEmpty(nota4.getText())){
            nota4.setError("Este Campo Não pode estar vazio!");
        }
    }

    private boolean validaCampos2(){
        boolean camposValidados = true;
        if (nota1.getText().toString().isEmpty()) {
            camposValidados = false;
        } else if (nota2.getText().toString().isEmpty()) {
            camposValidados = false;
        } else if (nota3.getText().toString().isEmpty()) {
            camposValidados = false;
        } else if (nota4.getText().toString().isEmpty()) {
            camposValidados = false;
        };

        return camposValidados;
    }

    public boolean validaCampos3(){
        return nota1.getText().toString().isEmpty()
                && nota2.getText().toString().isEmpty()
                && nota3.getText().toString().isEmpty()
                && nota4.getText().toString().isEmpty();
    }

    private void initComponents() {
        nota1 = findViewById(R.id.nota1);
        nota2 = findViewById(R.id.nota2);
        nota3 = findViewById(R.id.nota3);
        nota4 = findViewById(R.id.nota4);
        numeroFaltas = findViewById(R.id.numeroFalta);
        btnCalcular = findViewById(R.id.btn_calcular);
        resultado = findViewById(R.id.txt_resultado);
    }
}