package com.example.myapplication1;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    int count=0;
    TextView textview;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        textview=findViewById(R.id.text2);

    }

    public void showToast(View view) {
        Toast.makeText(this, "hello world", Toast.LENGTH_SHORT).show();
    }

    public void countUp(View view) {
        count++;
        textview.setText(count+"");
    }
}