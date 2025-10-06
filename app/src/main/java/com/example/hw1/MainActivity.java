package com.example.hw1;

import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText etCount;
    private   Button up,down,right,left;
    private   ImageView imgH,imgS;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etCount = findViewById(R.id.counterr);
        up = findViewById(R.id.btnUp);
        left = findViewById(R.id.btnLeft);
        right = findViewById(R.id.btnRight);
        down = findViewById(R.id.btndown);
        imgH = findViewById(R.id.imageView);
        final int [] lives = {5};
        etCount.setText("Lives : " + lives[0]+" ");
        right.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                imgH.setX(imgH.getX() + 10);
                Toast.makeText(MainActivity.this, imgH.getX()+", " +imgH.getY(), Toast.LENGTH_SHORT).show();
                if (imgH.getX() <=-30 || imgH.getX()>=650){
                    imgH.setImageResource(R.drawable.messisad);
                    lives[0]--;
                    etCount.setText("Lives : " + lives[0]+" ");
                }else imgH.setImageResource(R.drawable.messihappy);
                if(lives[0] == 0){
                    finish();
                    System.exit(0);
                }
            }
        });
        left.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                imgH.setX(imgH.getX() - 10);
                Toast.makeText(MainActivity.this, imgH.getX()+", " +imgH.getY(), Toast.LENGTH_SHORT).show();
                if (imgH.getX() <=-30 || imgH.getX()>=650){
                    imgH.setImageResource(R.drawable.messisad);
                    lives[0]--;
                    etCount.setText("Lives : " + lives[0]+" ");
                }else imgH.setImageResource(R.drawable.messihappy);
                if(lives[0] == 0){
                    finish();
                    System.exit(0);
                }
            }
        });
        up.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                imgH.setY(imgH.getY() - 10);
                Toast.makeText(MainActivity.this, imgH.getX()+", " +imgH.getY(), Toast.LENGTH_SHORT).show();
                if (imgH.getY() <=-4 || imgH.getY()>=386){
                    imgH.setImageResource(R.drawable.messisad);
                    lives[0]--;
                    etCount.setText("Lives : " + lives[0]+" ");
                }else imgH.setImageResource(R.drawable.messihappy);
                if(lives[0] == 0){
                    finish();
                    System.exit(0);
                }
            }
        });
        down.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                imgH.setY(imgH.getY() + 10);
                Toast.makeText(MainActivity.this, imgH.getX()+", " +imgH.getY(), Toast.LENGTH_SHORT).show();
                if (imgH.getY() <=-4 || imgH.getY()>=386){
                    imgH.setImageResource(R.drawable.messisad);
                    lives[0]--;
                    etCount.setText("Lives : " + lives[0]+" ");
                }else imgH.setImageResource(R.drawable.messihappy);
                if(lives[0] == 0){
                    finish();
                    System.exit(0);
                }
            }
        });
        }}
