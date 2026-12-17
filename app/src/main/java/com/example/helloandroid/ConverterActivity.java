package com.example.helloandroid;

import android.app.Activity;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import java.util.Locale;

public class ConverterActivity extends Activity {
    private EditText editTextCelsius;
    private EditText editTextFahrenheit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        String name = getIntent().getStringExtra(App1Activity.EXTRA_NAME);
        if (name != null && !name.isEmpty()) {
            Toast.makeText(this, getString(R.string.app1_welcome, name), Toast.LENGTH_SHORT).show();
        }

        editTextCelsius = findViewById(R.id.editTextValeur_celcius);
        editTextFahrenheit = findViewById(R.id.editTextValeur_fahrenheit);

        findViewById(R.id.buttonConvertir_F).setOnClickListener(view -> convertCelsiusToFahrenheit());
        findViewById(R.id.buttonConvertir_C).setOnClickListener(view -> convertFahrenheitToCelsius());
    }

    private void convertCelsiusToFahrenheit() {
        Float celsius = readValue(editTextCelsius);
        if (celsius == null) {
            return;
        }

        float fahrenheit = (celsius * 9 / 5) + 32;
        editTextFahrenheit.setText(String.format(Locale.getDefault(), "%.1f", fahrenheit));
    }

    private void convertFahrenheitToCelsius() {
        Float fahrenheit = readValue(editTextFahrenheit);
        if (fahrenheit == null) {
            return;
        }

        float celsius = (fahrenheit - 32) * 5 / 9;
        editTextCelsius.setText(String.format(Locale.getDefault(), "%.1f", celsius));
    }

    private Float readValue(EditText input) {
        String value = input.getText().toString().trim().replace(',', '.');
        if (value.isEmpty()) {
            input.setError(getString(R.string.enter_temperature));
            input.requestFocus();
            return null;
        }

        try {
            return Float.parseFloat(value);
        } catch (NumberFormatException exception) {
            input.setError(getString(R.string.enter_temperature));
            input.requestFocus();
            Toast.makeText(this, R.string.invalid_temperature, Toast.LENGTH_SHORT).show();
            return null;
        }
    }
}
