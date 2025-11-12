package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

import soup.neumorphism.NeumorphButton;

public class A_BUET_university extends AppCompatActivity {
    NeumorphButton pdf1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_abuet_university);

        pdf1=findViewById(R.id.Number1);


        //___________________BUET____________________________
        pdf1.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/15Gh_RNCjC5VMOqLStFcO9pGqXi93O1_n/view?usp=sharing";
            startActivity(new Intent(A_BUET_university.this, Pdf.class));
        });

    }
}