package com.example.hw1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText etCount;
    Button up,down,right,left;
    ImageView imgH,imgS;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etCount = findViewById(R.id.counterr);
        up = findViewById(R.id.btnUp);
        left = findViewById(R.id.btnLeft);
        right = findViewById(R.id.btnRight);
        down = findViewById(R.id.btndown);
        imgH = findViewById(R.id.imageViewMessi);
        right.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                imgH.setX(imgH.getX() + 10);
            }
        });
        left.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                imgH.setX(imgH.getX() - 10);
            }
        });
        up.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                imgH.setY(imgH.getY() + 10);
            }
        });
        down.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                imgH.setY(imgH.getY() - 10);
            }
        });
        }}
