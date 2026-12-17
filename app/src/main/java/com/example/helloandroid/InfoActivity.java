package com.example.helloandroid;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

public class InfoActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main5);

        String nom = getIntent().getStringExtra(FormActivity.EXTRA_NOM);
        String postnom = getIntent().getStringExtra(FormActivity.EXTRA_POSTNOM);
        if (nom == null || postnom == null) {
            Toast.makeText(this, "Aucune information reçue", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        TextView textViewNom = findViewById(R.id.textViewNom);
        textViewNom.setText(nom);

        TextView textViewPostnom = findViewById(R.id.textViewPostnom);
        textViewPostnom.setText(postnom);

        TextView textViewSeekBarValue = findViewById(R.id.textViewApp1SeekbarValue);
        if (getIntent().hasExtra(App1Activity.EXTRA_SEEKBAR_PROGRESS)) {
            int progress = getIntent().getIntExtra(App1Activity.EXTRA_SEEKBAR_PROGRESS, 0);
            textViewSeekBarValue.setText(getString(R.string.app1_seekbar_result, progress));
            textViewSeekBarValue.setVisibility(View.VISIBLE);
        }
    }
}
