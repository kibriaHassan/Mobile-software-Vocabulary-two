package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

import soup.neumorphism.NeumorphButton;

public class M_Matrices extends AppCompatActivity {


    NeumorphButton pdf1,pdf2,pdf3,pdf4;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mmatrices);


        pdf1=findViewById(R.id.Math113);
        pdf2=findViewById(R.id.Math123);
        pdf3=findViewById(R.id.Math114);
        pdf4=findViewById(R.id.Math124);




        pdf1.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1dqcRq1peZ1__nHnq313okW6jnJwdCGkG/view?usp=sharing";
            startActivity(new Intent(M_Matrices.this, Pdf.class));
        });

  pdf2.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1gsOCsZjz2LnbgQx7N3S6MREQu_ZXSjx9/view?usp=sharing";
            startActivity(new Intent(M_Matrices.this, Pdf.class));
        });


    pdf3.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/192krFW6es_D54KgotCwbe32UWikjiWtI/view?usp=sharing";
            startActivity(new Intent(M_Matrices.this, Pdf.class));
        });

  pdf4.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/18lJP_xQmSRKnHxTfDua2EYYag3W4glN4/view?usp=sharing";
            startActivity(new Intent(M_Matrices.this, Pdf.class));
        });










    }
}