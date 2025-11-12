package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

import soup.neumorphism.NeumorphButton;

public class A_JU_university extends AppCompatActivity {

    NeumorphButton pdf1,pdf2,pdf3,pdf4;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aju_university);

        pdf1=findViewById(R.id.Number1);
        pdf2=findViewById(R.id.Number2);
        pdf3=findViewById(R.id.Number3);
        pdf4=findViewById(R.id.Number4);

        //______________H_____2023-2019____________________________
        pdf1.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1UkS1Aa2lfSGxUaU22eoWpp-CPlIGPItw/view?usp=sharing";
            startActivity(new Intent(A_JU_university.this, Pdf.class));
        });
  //______________A_____Joykoli____________________________
        pdf2.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1UYZhkBe5OWLU6VYpDHPoWYVKxDi_qP05/view?usp=sharing";
            startActivity(new Intent(A_JU_university.this, Pdf.class));
        });
  //______________C_____Joykoli____________________________
        pdf3.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1UYlhCM7N-zD-dEhz4rphVo5p_FPY3R_u/view?usp=sharing";
            startActivity(new Intent(A_JU_university.this, Pdf.class));
        });
  //______________F_____Joykoli____________________________
        pdf4.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1UbW0g1wt0jnvbpOOwjqvIDnW-pr6ANId/view?usp=sharing";
            startActivity(new Intent(A_JU_university.this, Pdf.class));
        });



    }
}