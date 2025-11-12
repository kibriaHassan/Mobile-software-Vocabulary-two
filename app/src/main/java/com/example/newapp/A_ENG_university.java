package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

import soup.neumorphism.NeumorphButton;

public class A_ENG_university extends AppCompatActivity {

    NeumorphButton pdf1,pdf2,pdf3,pdf4,pdf5,pdf6,pdf7,pdf8,pdf9,pdf10;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aeng_university);

        pdf1=findViewById(R.id.Number1);
        pdf2=findViewById(R.id.Number2);
        pdf3=findViewById(R.id.Number3);
        pdf4=findViewById(R.id.Number4);
        pdf5=findViewById(R.id.Number5);
        pdf6=findViewById(R.id.Number6);
        pdf7=findViewById(R.id.BUTEX);
        pdf8=findViewById(R.id.CUET);
        pdf9=findViewById(R.id.KUET);
        pdf10=findViewById(R.id.RUET);

        //___________________কনসেপ্ট বুক =রসায়ন -১ম____________________________
        pdf1.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1VLyjfHMWNfuc2JXBC8b9UZ2o5SOq8bUA/view?usp=sharing";
            startActivity(new Intent(A_ENG_university.this, Pdf.class));
        });

          //___________________কনসেপ্ট বুক=রসায়ন -২য়____________________________
        pdf2.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1VMqXXC_P0zCw5k4ZZ2e9hy3PUrhDqX0_/view?usp=sharing";
            startActivity(new Intent(A_ENG_university.this, Pdf.class));
        });

          //___________________কনসেপ্ট বুক=উচ্চতর গণিত -১ম____________________________
        pdf3.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1Up2ioQXB--kJ6PFgascLfg2QCq8hI2RJ/view?usp=sharing";
            startActivity(new Intent(A_ENG_university.this, Pdf.class));
        });

          //___________________কনসেপ্ট বুক=উচ্চতর গণিত -২য়____________________________
        pdf4.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1V01fqbKwc4zdBwFzMq3J3zCxAx2_hlgB/view?usp=sharing";
            startActivity(new Intent(A_ENG_university.this, Pdf.class));
        });

          //___________________কনসেপ্ট বুক=পদার্থ -১ম____________________________
        pdf5.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1V01fqbKwc4zdBwFzMq3J3zCxAx2_hlgB/view?usp=sharing";
            startActivity(new Intent(A_ENG_university.this, Pdf.class));
        });

          //___________________কনসেপ্ট বুক=পদার্থ -২য়____________________________
        pdf6.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1VHRiU68prDRIWzYWzJ9KBjb7fXERfvx_/view?usp=sharing";
            startActivity(new Intent(A_ENG_university.this, Pdf.class));
        });

    //___________________BUTEX____________________________
        pdf7.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/15JxPNyzF3OvxLWU00x6OH0EFk6Qc5Vlx/view?usp=sharing";
            startActivity(new Intent(A_ENG_university.this, Pdf.class));
        });

          //___________________CUET____________________________
        pdf8.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/15Gily-kKjfYVKb9ufqlL1MAnhSSkqc-K/view?usp=sharing";
            startActivity(new Intent(A_ENG_university.this, Pdf.class));
        });

          //___________________KUET____________________________
        pdf9.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/15JseHmnahqOsDXniArjUqscAel1lsXYw/view?usp=sharing";
            startActivity(new Intent(A_ENG_university.this, Pdf.class));
        });

          //___________________RUTE____________________________
        pdf10.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/15IiPO_E7wda1GMLbGcbowDxxEtZm-D5Q/view?usp=sharing";
            startActivity(new Intent(A_ENG_university.this, Pdf.class));
        });






    }
}