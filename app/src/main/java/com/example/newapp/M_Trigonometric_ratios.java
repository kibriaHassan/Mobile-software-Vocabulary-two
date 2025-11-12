package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

import soup.neumorphism.NeumorphButton;

public class M_Trigonometric_ratios extends AppCompatActivity {



    NeumorphButton pdf1,pdf2,pdf3,pdf4,pdf5,pdf6,pdf7,pdf8,pdf9,pdf10,pdf11,pdf12;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mtrigonometric_ratios);

        pdf1=findViewById(R.id.Math312);
        pdf2=findViewById(R.id.Math322);
        pdf3=findViewById(R.id.Math332);
        pdf4=findViewById(R.id.Math313);
        pdf5=findViewById(R.id.Math323);
        pdf6=findViewById(R.id.Math333);
        pdf7=findViewById(R.id.Math311);
        pdf8=findViewById(R.id.Math321);
        pdf9=findViewById(R.id.Math331);
        pdf10=findViewById(R.id.Math31);
        pdf11=findViewById(R.id.Math32);
        pdf12=findViewById(R.id.Math33);



        //==================মোঃ রফিকুল ইসলাম (রূপন্তী প্রকাশনী)====================================================

        pdf1.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1iLfdA7a7ufWRntg57YlUgjk-f5h621nu/view?usp=sharing";
            startActivity(new Intent(M_Trigonometric_ratios.this, Pdf.class));
        });
        pdf2.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1ibdcKzDzXtxmmUepk7t1A4Bve3tqWDJq/view?usp=sharing";
            startActivity(new Intent(M_Trigonometric_ratios.this, Pdf.class));
        });
 pdf3.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1ibdcKzDzXtxmmUepk7t1A4Bve3tqWDJq/view?usp=sharing";
            startActivity(new Intent(M_Trigonometric_ratios.this, Pdf.class));
        });

//============================মোঃ কেতাব উদ্দীন============================================================

        pdf4.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1iLfdA7a7ufWRntg57YlUgjk-f5h621nu/view?usp=sharing";
            startActivity(new Intent(M_Trigonometric_ratios.this, Pdf.class));
        });
        pdf5.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1ibdcKzDzXtxmmUepk7t1A4Bve3tqWDJq/view?usp=sharing";
            startActivity(new Intent(M_Trigonometric_ratios.this, Pdf.class));
        });
        pdf6.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1ibdcKzDzXtxmmUepk7t1A4Bve3tqWDJq/view?usp=sharing";
            startActivity(new Intent(M_Trigonometric_ratios.this, Pdf.class));
        });


//==========================অসীম কুমার সাহা( অক্ষর পত্র)================================================

        pdf7.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(M_Trigonometric_ratios.this, Pdf.class));
        });
        pdf8.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(M_Trigonometric_ratios.this, Pdf.class));
        });
        pdf9.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(M_Trigonometric_ratios.this, Pdf.class));
        });


//===========================এস এউ আহাম্মাদ/এস এউ জব্বার=============================================

        pdf10.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(M_Trigonometric_ratios.this, Pdf.class));
        });
        pdf11.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(M_Trigonometric_ratios.this, Pdf.class));
        });
        pdf12.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1pG6LCN_yJTEhfbu2ty2NXX7Jbl0iy28t/view?usp=sharing";
            startActivity(new Intent(M_Trigonometric_ratios.this, Pdf.class));
        });

    }
}