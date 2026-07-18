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

public class Sphere extends AppCompatActivity {

    TextView title;
    TextView result;
    EditText et;
    Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sphere);

        title = findViewById(R.id.textView3);
        result = findViewById(R.id.resultText);
        et = findViewById(R.id.editText2);
        btn = findViewById(R.id.button);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String radius = et.getText().toString();
                int r = Integer.parseInt(radius);
                double volume = ((double) 4 /3)*3.14159*r*r*r;
                result.setText("V = "+ String.format("%.4f", volume) +" m^3");
            }
        });
    }
}