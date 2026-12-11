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
        Double celsius = lireValeur(mEditTextValeur_celcius);
        if (celsius == null) {
            return;
        }

        double fahrenheit = celsius * 9 / 5 + 32;
        afficherResultat(mEditTextValeur_fahrenheit, fahrenheit);
    }

    private void convertirFahrenheitToCelsius() {
        Double fahrenheit = lireValeur(mEditTextValeur_fahrenheit);
        if (fahrenheit == null) {
            return;
        }

        double celsius = (fahrenheit - 32) * 5 / 9;
        afficherResultat(mEditTextValeur_celcius, celsius);
    }

    private Double lireValeur(EditText champ) {
        String texte = champ.getText().toString().trim().replace(',', '.');
        if (texte.isEmpty()) {
            Toast.makeText(this, "Saisis une température à convertir.", Toast.LENGTH_SHORT).show();
            return null;
        }

        try {
            double valeur = Double.parseDouble(texte);
            if (Double.isNaN(valeur) || Double.isInfinite(valeur)) {
                throw new NumberFormatException();
            }
            return valeur;
        } catch (NumberFormatException e) {
            Toast.makeText(this, "La température saisie n'est pas valide.", Toast.LENGTH_SHORT).show();
            return null;
        }
    }

    private void afficherResultat(EditText champ, double valeur) {
        champ.setText(String.format(Locale.getDefault(), "%.2f", valeur));
    }
}
