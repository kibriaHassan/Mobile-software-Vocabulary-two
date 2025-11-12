package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

import soup.neumorphism.NeumorphButton;

public class H_chemistery extends AppCompatActivity {
    NeumorphButton pdf1,pdf2,pdf3,pdf4,pdf5,pdf6,pdf7,pdf8,pdf9,pdf10;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hchemistery);


        pdf1=findViewById(R.id.Chapter1);
        pdf2=findViewById(R.id.Chapter2);
        pdf3=findViewById(R.id.Chapter3);
        pdf4=findViewById(R.id.Chapter4);
        pdf5=findViewById(R.id.Chapter5);
        pdf6=findViewById(R.id.Chapter6);
        pdf7=findViewById(R.id.Chapter7);
        pdf8=findViewById(R.id.Chapter8);
        pdf9=findViewById(R.id.Chapter9);
        pdf10=findViewById(R.id.Chapter10);



        //___________________১ম____________________________
        pdf1.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(H_chemistery.this, Pdf.class));
        });
        pdf2.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(H_chemistery.this, Pdf.class));
        });
        pdf3.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(H_chemistery.this, Pdf.class));
        });
        pdf4.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(H_chemistery.this, Pdf.class));
        });
        pdf5.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(H_chemistery.this, Pdf.class));
        });


        //========================2==========================


        pdf6.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(H_chemistery.this, Pdf.class));
        });
        pdf7.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(H_chemistery.this, Pdf.class));
        });
        pdf8.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(H_chemistery.this, Pdf.class));
        });
        pdf9.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(H_chemistery.this, Pdf.class));
        });
        pdf10.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(H_chemistery.this, Pdf.class));
        });



    }
}