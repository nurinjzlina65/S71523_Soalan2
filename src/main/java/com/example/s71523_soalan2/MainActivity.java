package com.example.s71523_soalan2;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;

public class MainActivity extends AppCompatActivity {
    TextView tvcounter;
    int counter = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d("Lifecycle", "onCreate");
        setContentView(R.layout.activity_main);
        tvcounter = findViewById(R.id.tvcounter);
        if (savedInstanceState != null) {
            counter = savedInstanceState.getInt("counter");
            counter++;
        }
        tvcounter.setText(String.valueOf(counter));
    }
    @Override
    protected void onStart() {
        super.onStart();
        Log.d("Lifecycle", "onStart");
    }
    @Override
    protected void onResume() {
        super.onResume();
        Log.d("Lifecycle", "onResume");
    }
    protected void onPause() {
        super.onPause();
        Log.d("Lifecycle", "onPause");
    }
    protected void onStop() {
        super.onStop();
        Log.d("Lifecycle", "onStop");
    }
    protected void onDestroy() {
        super.onDestroy();
        Log.d("Lifecycle", "onDestroy");
    }
}