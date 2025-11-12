package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

import soup.neumorphism.NeumorphButton;

public class M_Vectors extends AppCompatActivity {



    NeumorphButton pdf1,pdf2,pdf3,pdf4;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mvectors);




        pdf1=findViewById(R.id.Math113);
        pdf2=findViewById(R.id.Math114);
        pdf3=findViewById(R.id.Math124);
        pdf4=findViewById(R.id.MathV);


        //===========================মোঃ রফিকুল ইসলাম (রূপন্তী প্রকাশনী)===========================================

        pdf1.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1i8REhPf9ii-RGFVCsxFPapcWqpTZSqZ1/view?usp=sharing";
            startActivity(new Intent(M_Vectors.this, Pdf.class));
        });



        //============================মোঃ কেতাব উদ্দীন========================================

        pdf2.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/18jNyx9312puLxt4dJPC3K_HEcdRyBU8S/view?usp=sharing";
            startActivity(new Intent(M_Vectors.this, Pdf.class));
        });


        pdf3.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/18ajSaBCvYROsgBCII8KkesPxrkEURfDD/view?usp=sharing";
            startActivity(new Intent(M_Vectors.this, Pdf.class));
        });


        pdf4.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/18ZSoDIjyqluSAub-7zS-p0IIPFy7LNgW/view?usp=sharing";
            startActivity(new Intent(M_Vectors.this, Pdf.class));
        });









    }
}