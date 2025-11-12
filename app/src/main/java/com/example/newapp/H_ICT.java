package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

import soup.neumorphism.NeumorphButton;

public class H_ICT extends AppCompatActivity {


    NeumorphButton pdf1,pdf2,pdf3,pdf4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hict);



        pdf1=findViewById(R.id.Simple1);
        pdf2=findViewById(R.id.Simple2);
        pdf3=findViewById(R.id.Keyword);
        pdf4=findViewById(R.id.Rule);


        pdf1.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1s_VLBDvyFMbeCuLvheQutRRbWeaxkzHc/view?usp=sharing";
            startActivity(new Intent(H_ICT.this, Pdf.class));
        });

        pdf2.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1sgZeJeH2Kr6dEHF4VdO-Juz2vlIkqENd/view?usp=sharing";
            startActivity(new Intent(H_ICT.this, Pdf.class));
        });

        pdf3.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1si_IxgdJR_C7F1lgAkt746BW60FecnMi/view?usp=sharing";
            startActivity(new Intent(H_ICT.this, Pdf.class));
        });

        pdf4.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1Xrh5SeVgh7FbAtf-BgLlAah-ErS-2UWl/view?usp=sharing";
            startActivity(new Intent(H_ICT.this, Pdf.class));
        });




    }
}