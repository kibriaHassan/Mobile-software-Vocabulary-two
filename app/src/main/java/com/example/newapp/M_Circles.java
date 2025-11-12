package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

import soup.neumorphism.NeumorphButton;

public class M_Circles extends AppCompatActivity {

    NeumorphButton pdf1,pdf2,pdf3,pdf4,pdf5,pdf6,pdf7,pdf8;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mcircles);


        pdf1=findViewById(R.id.Math113);
        pdf2=findViewById(R.id.Math123);
        pdf3=findViewById(R.id.Math114);
        pdf4=findViewById(R.id.Math124);
        pdf5=findViewById(R.id.Math11);
        pdf6=findViewById(R.id.Math42);
        pdf7=findViewById(R.id.Math112);
        pdf8=findViewById(R.id.Math122);

        //=========================মোঃ রফিকুল ইসলাম (রূপন্তী প্রকাশনী)=================================================

        pdf1.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1iG_UIi_E6oQqfvb6wk6NDngCi_iy79ry/view?usp=sharing";
            startActivity(new Intent(M_Circles.this, Pdf.class));
        });
pdf2.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1i2dIm4zuYAIMieve8gUJ8ZIfaL3mYhQS/view?usp=sharing";
            startActivity(new Intent(M_Circles.this, Pdf.class));
        });
//============================মোঃ কেতাব উদ্দীন===========================================


        pdf3.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/18-DMLN1rEzJeEs527L2kRcnbBmtrki2B/view?usp=sharing";
            startActivity(new Intent(M_Circles.this, Pdf.class));
        });
        pdf4.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/17yyUhzFMd0lrh8iVigjqDqW-UCvDSOmm/view?usp=sharing";
            startActivity(new Intent(M_Circles.this, Pdf.class));
        });

//==================================অসীম কুমার সাহা( অক্ষর পত্র)=================================================

        pdf7.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(M_Circles.this, Pdf.class));
        });
        pdf8.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(M_Circles.this, Pdf.class));
        });

        //=========================এস এউ আহাম্মাদ/এস এউ জব্বার======================================================================

        pdf5.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(M_Circles.this, Pdf.class));
        });
        pdf6.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(M_Circles.this, Pdf.class));
        });

    }
}