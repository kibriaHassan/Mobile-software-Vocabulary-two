package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

import soup.neumorphism.NeumorphButton;

public class M_Functions extends AppCompatActivity {

    NeumorphButton pdf1,pdf2,pdf3,pdf4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mfunctions);


        pdf1=findViewById(R.id.Math113);
        pdf2=findViewById(R.id.Math114);
        pdf3=findViewById(R.id.Math112);
        pdf4=findViewById(R.id.Math11);



        //======================মোঃ রফিকুল ইসলাম (রূপন্তী প্রকাশনী)=======================================

        pdf1.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1jihdJjqD3h1UThfMotYVz0KMbzbZ1t6v/view?usp=sharing";
            startActivity(new Intent(M_Functions.this, Pdf.class));
        });


        //=======================মোঃ কেতাব উদ্দীন=====================================================
        pdf2.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(M_Functions.this, Pdf.class));
        });


        //=======================অসীম কুমার সাহা( অক্ষর পত্র)===========================================
        pdf3.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(M_Functions.this, Pdf.class));
        });



        //========================এস এউ আহাম্মাদ/এস এউ জব্বার=========================================

        pdf4.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(M_Functions.this, Pdf.class));
        });


    }
}