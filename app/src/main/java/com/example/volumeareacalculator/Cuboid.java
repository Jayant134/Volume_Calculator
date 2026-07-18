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

public class Cuboid extends AppCompatActivity {

    TextView title;
    TextView result;
    EditText length;
    EditText breadth;
    EditText height;
    Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cuboid);

        title = findViewById(R.id.textView3);
        result = findViewById(R.id.resultText);
        length = findViewById(R.id.editText2);
        breadth = findViewById(R.id.editText3);
        height = findViewById(R.id.editText4);
        btn = findViewById(R.id.button);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String len = length.getText().toString();
                int l = Integer.parseInt(len);
                String bre = breadth.getText().toString();
                int b = Integer.parseInt(bre);
                String hei = height.getText().toString();
                int h = Integer.parseInt(hei);
                double volume = l*b*h;
                result.setText("V = "+ String.format("%.4f", volume) +" m^3");
            }
        });
    }
}