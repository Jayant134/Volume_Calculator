package com.example.volumeareacalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Cylinder extends AppCompatActivity {

    TextView title;
    TextView result;
    EditText radius;
    EditText height;
    Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cylinder);

        title = findViewById(R.id.textView3);
        result = findViewById(R.id.resultText);
        radius = findViewById(R.id.editText2);
        height = findViewById(R.id.editText3);
        btn = findViewById(R.id.button);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String rad = radius.getText().toString();
                int r = Integer.parseInt(rad);
                String hei = height.getText().toString();
                int h = Integer.parseInt(hei);
                double volume = 3.14159*r*r*h;
                result.setText("V = "+ String.format("%.4f", volume) +" m^3");
            }
        });
    }
}