package com.example.helloandroid;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView tv = new TextView(this);
        tv.setText("Hello World !");
        tv.setTextSize(28);
        tv.setGravity(Gravity.CENTER);
        setContentView(tv);

        @Override
        protected void onStop() 
        {
            super.onStop();
            Toast t;
            t = Toast.makeText(this, "onStop() called", Toast.LENGTH_SHORT);
            t.show();
            super.onRestart();
            Toast t;
            t = Toast.makeText(this, "onRestart() called", Toast.LENGTH_SHORT);
            t.show();
            super.onDestroy();
            Toast t;
            t = Toast.makeText(this, "onDestroy() called", Toast.LENGTH_SHORT);
            t.show();
        }
    }
}
