package com.example.helloandroid;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Toast;

public class App1Activity extends Activity {
    public static final String EXTRA_NAME = "com.example.helloandroid.EXTRA_NAME";
    public static final String EXTRA_SEEKBAR_PROGRESS =
            "com.example.helloandroid.EXTRA_SEEKBAR_PROGRESS";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main7);

        EditText nameInput = findViewById(R.id.editTextApp1Name);
        CheckBox confirmation = findViewById(R.id.checkBoxApp1Confirmation);
        SeekBar seekBar = findViewById(R.id.seekBarApp1Parameter);

        findViewById(R.id.buttonApp1Converter).setOnClickListener(view -> {
            String name = getValidatedName(nameInput, confirmation);
            if (name == null) {
                return;
            }

            Intent intent = new Intent(this, ConverterActivity.class);
            intent.putExtra(EXTRA_NAME, name);
            startActivity(intent);
        });
        findViewById(R.id.buttonApp1Form).setOnClickListener(view -> {
            String name = getValidatedName(nameInput, confirmation);
            if (name == null) {
                return;
            }

            Bundle extras = new Bundle();
            extras.putString(EXTRA_NAME, name);
            extras.putInt(EXTRA_SEEKBAR_PROGRESS, seekBar.getProgress());
            Intent intent = new Intent(this, FormActivity.class);
            intent.putExtras(extras);
            startActivity(intent);
        });
    }

    private String getValidatedName(EditText nameInput, CheckBox confirmation) {
        String name = nameInput.getText().toString().trim();
        if (name.isEmpty()) {
            nameInput.setError(getString(R.string.app1_name_required));
            nameInput.requestFocus();
            return null;
        }
        if (!confirmation.isChecked()) {
            Toast.makeText(this, R.string.app1_confirmation_required, Toast.LENGTH_SHORT).show();
            return null;
        }

        return name;
    }
}
