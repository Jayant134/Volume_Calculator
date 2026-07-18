package com.example.volumeareacalculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    //1- AdapterView
    GridView gridView;
    //2-Data Source
    ArrayList<Shape> shapeArrayList;
    //3-Custom Adapter
    MyCustomAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        gridView = findViewById(R.id.gridView);
        shapeArrayList = new ArrayList<>();
        Shape s1 = new Shape("Cylinder", R.drawable.cylinder);
        Shape s2 = new Shape("Sphere", R.drawable.sphere);
        Shape s3 = new Shape("Cube", R.drawable.cube);
        Shape s4 = new Shape("Cuboid", R.drawable.cuboid);
        shapeArrayList.add(s1);
        shapeArrayList.add(s2);
        shapeArrayList.add(s3);
        shapeArrayList.add(s4);

        adapter = new MyCustomAdapter(shapeArrayList, getApplicationContext());
        gridView.setAdapter(adapter);

        //linking all shapes activities with gridview using intents

        //Sphere
        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long l) {
                switch (position){
                    case 0:
                        Intent i1 = new Intent(getApplicationContext(), Cylinder.class);
                        startActivity(i1);
                        break;
                    case 1:
                        Intent i2 = new Intent(getApplicationContext(), Sphere.class);
                        startActivity(i2);
                        break;
                    case 2:
                        Intent i3 = new Intent(getApplicationContext(), Cube.class);
                        startActivity(i3);
                        break;
                    default:
                        Intent i4 = new Intent(getApplicationContext(), Cuboid.class);
                        startActivity(i4);
                }
            }
        });
    }
}