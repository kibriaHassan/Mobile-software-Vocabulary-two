package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

import soup.neumorphism.NeumorphButton;

public class H_biology extends AppCompatActivity {

    NeumorphButton pdf1,pdf2,pdf3,pdf4,pdf5,pdf6,pdf7,pdf8,pdf9,pdf10,pdf11,pdf12,pdf13,pdf14,pdf15,pdf16,pdf17,pdf18,pdf19,pdf20;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hbiology);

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
        pdf11=findViewById(R.id.Chapter11);
        pdf12=findViewById(R.id.Chapter12);
        pdf13=findViewById(R.id.Chapter13);
        pdf14=findViewById(R.id.Chapter14);
        pdf15=findViewById(R.id.Chapter15);
        pdf16=findViewById(R.id.Chapter16);
        pdf17=findViewById(R.id.Chapter17);
        pdf18=findViewById(R.id.Chapter18);
        pdf19=findViewById(R.id.Chapter19);
        pdf20=findViewById(R.id.Chapter20);

        //___________________১ম____________________________
        pdf1.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1fgLzm2KzI6YxbE3C7Vm9z85WOq6vMuMC/view?usp=sharing";
            startActivity(new Intent(H_biology.this, Pdf.class));
        });
 pdf2.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1fPcc7JHA9c8lV2vtyuMAnhxE3KWVYQWV/view?usp=sharing";
            startActivity(new Intent(H_biology.this, Pdf.class));
        });
 pdf3.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1fqER4gnFTJ7fRDUJ8akzDH2DZlPRArCn/view?usp=sharing";
            startActivity(new Intent(H_biology.this, Pdf.class));
        });
 pdf4.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1fyv7kKDcgoRvZOEQvf_7d06wJMscJnRk/view?usp=sharing";
            startActivity(new Intent(H_biology.this, Pdf.class));
        });
 pdf5.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1fxz7rxF7rwh_Hki8Ou81NsFG8DBPzqao/view?usp=sharing";
            startActivity(new Intent(H_biology.this, Pdf.class));
        });
 pdf6.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1fOkbhxNgkor8GVZWx-a9dIud1df0i_Y2/view?usp=sharing";
            startActivity(new Intent(H_biology.this, Pdf.class));
        });
 pdf7.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1fI_G6g6OX5J6KH8DFRgBGEVnzt984-I-/view?usp=sharing";
            startActivity(new Intent(H_biology.this, Pdf.class));
        });
 pdf8.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1fM5TLFZiwSma02X3HCCySi5FHByW9mtv/view?usp=sharing";
            startActivity(new Intent(H_biology.this, Pdf.class));
        });
 pdf9.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1f5PXVWGB2Zzmug57aGSRyr9AaJYYrpg5/view?usp=sharing";
            startActivity(new Intent(H_biology.this, Pdf.class));
        });
 pdf10.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1fIZuat3fcY-WlE2OCjUu7Rlse1XWNNdT/view?usp=sharing";
            startActivity(new Intent(H_biology.this, Pdf.class));
        });
        //___________________2___________________________
        pdf11.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1fQdpng93OvzLEBrZ6lDyMZmIfq67bkT4/view?usp=sharing";
            startActivity(new Intent(H_biology.this, Pdf.class));
        });
        pdf12.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1fZTbWzVejXIZWqSNZHGRFRLtHtGwpF3k/view?usp=sharing";
            startActivity(new Intent(H_biology.this, Pdf.class));
        });
        pdf13.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1fXID7e1NAJoJTxnhj6T9QHagsagdBaEQ/view?usp=sharing";
            startActivity(new Intent(H_biology.this, Pdf.class));
        });
        pdf14.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1fgVNjO91FSd1IelF6CDbHHI9HF0yNMVX/view?usp=sharing";
            startActivity(new Intent(H_biology.this, Pdf.class));
        });
        pdf15.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1fej_GqdukeC-ZmKPRwML12TAzj1GaAED/view?usp=sharing";
            startActivity(new Intent(H_biology.this, Pdf.class));
        });
        pdf16.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1fcjzRp5m5N8aIu-cQWYpWRl4_tx1ZdZ3/view?usp=sharing";
            startActivity(new Intent(H_biology.this, Pdf.class));
        });
        pdf17.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1ei9GhA8KHMPxF3l64OzKtL0T2sFvoyLe/view?usp=sharing";
            startActivity(new Intent(H_biology.this, Pdf.class));
        });
        pdf18.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1eb4IYaQJ86zLjQpa7xe4lagzAilXlgx7/view?usp=sharing";
            startActivity(new Intent(H_biology.this, Pdf.class));
        });
        pdf19.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1ePIhNbyIWAuu9KvOuRQtz3Otee3iU7P6/view?usp=sharing";
            startActivity(new Intent(H_biology.this, Pdf.class));
        });
        pdf20.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1efYaj3P7dppocKJXSl3BVqfXTaUbX3aD/view?usp=sharing";
            startActivity(new Intent(H_biology.this, Pdf.class));
        });

    }
}