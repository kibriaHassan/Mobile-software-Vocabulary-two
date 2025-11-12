package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

import soup.neumorphism.NeumorphButton;

public class M_Integration extends AppCompatActivity {


    NeumorphButton pdf1,pdf2,pdf3,pdf4,pdf5,pdf6,pdf7;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mintegration);



        pdf1=findViewById(R.id.Math312);
        pdf2=findViewById(R.id.Math322);
        pdf3=findViewById(R.id.Math332);
        pdf4=findViewById(R.id.Math342);
        pdf5=findViewById(R.id.Math352);
        pdf6=findViewById(R.id.Math362);
        pdf7=findViewById(R.id.Math372);


        pdf1.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1lK0XkvAQLfhrzSPhfrO9JAlqsLgvCefu/view?usp=sharing";
            startActivity(new Intent(M_Integration.this, Pdf.class));
        });
        pdf2.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1lLazCYyo3viDN1HujTm-KhJMNsowg3wz/view?usp=sharing";
            startActivity(new Intent(M_Integration.this, Pdf.class));
        });

 pdf3.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1lO8-AIRBEK2bzJZJDGFldf7L8b5GlTED/view?usp=sharing";
            startActivity(new Intent(M_Integration.this, Pdf.class));
        });
        pdf4.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1lQM9l3sjNmYfTnJGc_o9jk7fYw9XGwfL/view?usp=sharing";
            startActivity(new Intent(M_Integration.this, Pdf.class));
        });

 pdf5.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1lUBNfjX1O3bcDA27x4FVQB1w04vkmF47/view?usp=sharing";
            startActivity(new Intent(M_Integration.this, Pdf.class));
        });
        pdf6.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1lce7hq9ZqEGizaK4ZsEe5q6qEUpByx1o/view?usp=sharing";
            startActivity(new Intent(M_Integration.this, Pdf.class));
        });

 pdf7.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1lhMlNaHFn46D07lZXpiobYxu79JlGInK/view?usp=sharing";
            startActivity(new Intent(M_Integration.this, Pdf.class));
        });





    }
}