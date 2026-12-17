package com.example.helloandroid;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

public class FormActivity extends Activity {
    public static final String EXTRA_NOM = "com.example.helloandroid.EXTRA_NOM";
    public static final String EXTRA_POSTNOM = "com.example.helloandroid.EXTRA_POSTNOM";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main4);

        EditText editTextNom = findViewById(R.id.editTextNom);
        EditText editTextPostnom = findViewById(R.id.editTextPostnom);
        Button buttonEnvoyer = findViewById(R.id.buttonEnvoyer);

        Bundle extras = getIntent().getExtras();
        boolean hasSeekBarProgress = extras != null
                && extras.containsKey(App1Activity.EXTRA_SEEKBAR_PROGRESS);
        int seekBarProgress = hasSeekBarProgress
                ? extras.getInt(App1Activity.EXTRA_SEEKBAR_PROGRESS)
                : 0;
        if (extras != null) {
            String nom = extras.getString(App1Activity.EXTRA_NAME);
            if (nom != null) {
                editTextNom.setText(nom);
            }
        }

        buttonEnvoyer.setOnClickListener(view -> {
            String nom = editTextNom.getText().toString().trim();
            if (nom.isEmpty()) {
                editTextNom.setError("Saisis ton nom");
                editTextNom.requestFocus();
                return;
            }

            Intent intent = new Intent(FormActivity.this, InfoActivity.class);
            intent.putExtra(EXTRA_NOM, nom);
            intent.putExtra(EXTRA_POSTNOM, editTextPostnom.getText().toString().trim());
            if (hasSeekBarProgress) {
                intent.putExtra(App1Activity.EXTRA_SEEKBAR_PROGRESS, seekBarProgress);
            }
            startActivity(intent);
        });
    }
}
