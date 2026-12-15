package com.example.helloandroid;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.util.Locale;

public class MainActivity extends Activity {
    private EditText mEditTextValeur_celcius;
    private EditText mEditTextValeur_fahrenheit;
    private Button mbuttonConvertirC;
    private Button mbuttonConvertirF;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);
        init();
    }

    @Override
    protected void onStop() {
        super.onStop();
        Toast.makeText(this, "onStop() called", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Toast.makeText(this, "onRestart() called", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Toast.makeText(this, "onDestroy() called", Toast.LENGTH_SHORT).show();
    }

    private void init() {
        mEditTextValeur_celcius = findViewById(R.id.editTextValeur_celcius);
        mEditTextValeur_fahrenheit = findViewById(R.id.editTextValeur_fahrenheit);
        mbuttonConvertirF = findViewById(R.id.buttonConvertir_F);
        mbuttonConvertirC = findViewById(R.id.buttonConvertir_C);
        ecouteurs();
    }

    private void ecouteurs() {
        mbuttonConvertirF.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                convertirCelsiusToFahrenheit();
            }
        });
        mbuttonConvertirC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                convertirFahrenheitToCelsius();
            }
        });
    }

    private void convertirCelsiusToFahrenheit() {
        String valeurCelsius = mEditTextValeur_celcius.getText().toString();
        float valeurCelsiusFloat = Float.parseFloat(valeurCelsius);
        float resultatFahrenheit = (valeurCelsiusFloat * 9 / 5) + 32;
        mEditTextValeur_fahrenheit.setText("" + resultatFahrenheit);
        mEditTextValeur_fahrenheit.setText("");
    }

    private void convertirFahrenheitToCelsius() {
        String valeurFahrenheit = mEditTextValeur_fahrenheit.getText().toString();
        float valeurFahrenheitFloat = Float.parseFloat(valeurFahrenheit);
        float resultatCelsius = (valeurFahrenheitFloat - 32) * 5 / 9;
        mEditTextValeur_celcius.setText("" + resultatCelsius);
        mEditTextValeur_celcius.setText("");
    }
}
