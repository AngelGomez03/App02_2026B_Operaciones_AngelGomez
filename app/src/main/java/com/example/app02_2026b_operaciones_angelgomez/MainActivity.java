package com.example.app02_2026b_operaciones_angelgomez;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText etValor1, etValor2;
    private ImageButton btSumar, btResta, btMultiplicar, btDividir, btExponenciar, btBorrar, btSalir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etValor1 = (EditText) findViewById(R.id.etValor1);
        etValor2 = (EditText) findViewById(R.id.etValor2);
        btSumar = (ImageButton) findViewById(R.id.btSumar);
        btResta = (ImageButton) findViewById(R.id.btResta);
        btMultiplicar = (ImageButton) findViewById(R.id.btMultiplicar);
        btDividir = (ImageButton) findViewById(R.id.btDividir);
        btExponenciar = (ImageButton) findViewById(R.id.btExponenciar);
        btBorrar = (ImageButton) findViewById(R.id.btBorrar);
        btSalir = (ImageButton) findViewById(R.id.btSalir);
    }

    public void sumar(View view) {
        String valor1 = etValor1.getText().toString();
        String valor2 = etValor2.getText().toString();
        if (TextUtils.isEmpty(valor1) || TextUtils.isEmpty(valor2)) {
            Toast.makeText(this, "debe ingresar un valor", Toast.LENGTH_LONG).show();
        } else {
            double n1 = Double.parseDouble(valor1);
            double n2 = Double.parseDouble(valor2);
            double suma = n1 + n2;
            enviarOperacion("El resultado de la SUMA es: ", "" + String.valueOf(suma));
        }
    }

    public void restar(View view) {
        String valor1 = etValor1.getText().toString();
        String valor2 = etValor2.getText().toString();
        if (TextUtils.isEmpty(valor1) || TextUtils.isEmpty(valor2)) {
            Toast.makeText(this, "debe ingresar un valor", Toast.LENGTH_LONG).show();
        } else {
            double n1 = Double.parseDouble(valor1);
            double n2 = Double.parseDouble(valor2);
            double resta = n1 - n2;
            enviarOperacion("El resultado de la RESTA es: ", "" + String.valueOf(resta));
        }
    }

    public void multiplicar(View view) {
        String valor1 = etValor1.getText().toString();
        String valor2 = etValor2.getText().toString();
        if (TextUtils.isEmpty(valor1) || TextUtils.isEmpty(valor2)) {
            Toast.makeText(this, "debe ingresar un valor", Toast.LENGTH_LONG).show();
        } else {
            double n1 = Double.parseDouble(valor1);
            double n2 = Double.parseDouble(valor2);
            double multiplicacion = n1 * n2;
            enviarOperacion("El resultado de la MULTIPLICACION es: ", "" + String.valueOf(multiplicacion));
        }
    }

    public void dividir(View view) {
        String valor1 = etValor1.getText().toString();
        String valor2 = etValor2.getText().toString();
        if (TextUtils.isEmpty(valor1) || TextUtils.isEmpty(valor2)) {
            Toast.makeText(this, "debe ingresar un valor", Toast.LENGTH_LONG).show();
        } else {
            double n1 = Double.parseDouble(valor1);
            double n2 = Double.parseDouble(valor2);
            if (n2 == 0) {
                Toast.makeText(this, "no se puede dividir entre 0", Toast.LENGTH_LONG).show();
            } else {
                double division = n1 / n2;
                enviarOperacion("El resultado de la DIVISION es: ", "" + String.valueOf(division));
            }
        }
    }

    public void exponenciar(View view) {
        String valor1 = etValor1.getText().toString();
        String valor2 = etValor2.getText().toString();
        if (TextUtils.isEmpty(valor1) || TextUtils.isEmpty(valor2)) {
            Toast.makeText(this, "debe ingresar un valor", Toast.LENGTH_LONG).show();
        } else {
            double n1 = Double.parseDouble(valor1);
            double n2 = Double.parseDouble(valor2);
            double potencia = Math.pow(n1, n2);
            enviarOperacion("El resultado de la POTENCIA es: ", "" + String.valueOf(potencia));
        }
    }

    public void enviarOperacion(String cab, String res) {
        Intent resulta = new Intent(getApplicationContext(), MainActivity2.class);
        resulta.putExtra("Cabecera", cab);
        resulta.putExtra("Resultado", res);
        startActivity(resulta);
    }

    public void borrar(View view) {
        etValor1.setText("");
        etValor2.setText("");
        btSumar.setEnabled(true);
        btResta.setEnabled(true);
        btMultiplicar.setEnabled(true);
        btDividir.setEnabled(true);
        btExponenciar.setEnabled(true);
        btBorrar.setEnabled(false);
        etValor1.requestFocus();
    }

    public void salir(View view) {
        System.exit(0);
    }
}