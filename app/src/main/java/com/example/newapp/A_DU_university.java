package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

import soup.neumorphism.NeumorphButton;

public class A_DU_university extends AppCompatActivity {
    NeumorphButton pdf1,pdf2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adu_university);


        pdf1=findViewById(R.id.Number1);

        //___________________2009-2020____________________________
        pdf1.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1U8zeQAbwQ9lM1Te1d2BXYjWB5aCwnoEn/view?usp=sharing";
            startActivity(new Intent(A_DU_university.this, Pdf.class));
        });





    }
}