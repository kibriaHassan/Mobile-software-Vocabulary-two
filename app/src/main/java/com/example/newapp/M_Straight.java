package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

import com.startapp.sdk.adsbase.StartAppAd;
import com.startapp.sdk.adsbase.StartAppSDK;

import soup.neumorphism.NeumorphButton;

public class M_Straight extends AppCompatActivity {

    NeumorphButton pdf1,pdf2,pdf3,pdf4,pdf5,pdf6,pdf7,pdf8,pdf9,pdf10,pdf11,pdf12,pdf13,pdf14;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mstraight);


        //___________________Ads____________________________
        StartAppSDK.setTestAdsEnabled(true);
        StartAppAd.disableSplash();
        //___________________Ads____________________________


        pdf1=findViewById(R.id.Math312);
        pdf2=findViewById(R.id.Math322);
        pdf3=findViewById(R.id.Math332);
        pdf4=findViewById(R.id.Math342);
        pdf5=findViewById(R.id.Math352);
        pdf6=findViewById(R.id.Math362);
        pdf7=findViewById(R.id.Math372);
        pdf8=findViewById(R.id.Math313);
        pdf9=findViewById(R.id.Math323);
        pdf10=findViewById(R.id.Math333);
        pdf11=findViewById(R.id.Math343);
        pdf12=findViewById(R.id.Math353);
        pdf13=findViewById(R.id.Math363);
        pdf14=findViewById(R.id.Math373);


//==============================================================================
        pdf1.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1h9edW4ACFmwxjirLJaWt0v5pe4JIYSsO/view?usp=sharing";
            startActivity(new Intent(M_Straight.this, Pdf.class));

        });

pdf2.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1hMcNFkyLUyK8-jdLkNKIjRQK76elEMyY/view?usp=sharing";
            startActivity(new Intent(M_Straight.this, Pdf.class));
    //___________________Ads____________________________
    StartAppAd.showAd(M_Straight.this);
    //___________________Ads____________________________
        });

pdf3.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1hUdEemZusE7gtPv0UsWw_7tSp-Pm712b/view?usp=sharing";
            startActivity(new Intent(M_Straight.this, Pdf.class));

        });

pdf4.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1hY4zhnpgSScXwnbr-JEU4zq5uoHHLql0/view?usp=sharing";
            startActivity(new Intent(M_Straight.this, Pdf.class));
    //___________________Ads____________________________
    StartAppAd.showAd(M_Straight.this);
    //___________________Ads____________________________
        });

pdf5.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1hb6gdJ-QRE_ZQ4k9u1b2Y644r5peVg1v/view?usp=sharing";
            startActivity(new Intent(M_Straight.this, Pdf.class));

        });

pdf6.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1hmCP9AXh7GcwXKKlaOoCW_T4rkpLVngP/view?usp=sharing";
            startActivity(new Intent(M_Straight.this, Pdf.class));
    //___________________Ads____________________________
    StartAppAd.showAd(M_Straight.this);
    //___________________Ads____________________________
        });

pdf7.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/1hmLnc03tVu10IhFPsJ-azir-IbAihKXG/view?usp=sharing";
            startActivity(new Intent(M_Straight.this, Pdf.class));

        });

//=============================মোঃ কেতাব উদ্দীন===================================================


        pdf8.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/183RxApZSKULo_6gUbBRXX58-iB6HsrRI/view?usp=sharing";
            startActivity(new Intent(M_Straight.this, Pdf.class));

        });

        pdf9.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/18GdlqHjTK_5uOIBdBE5nGNpOgGI9Zgx-/view?usp=sharing";
            startActivity(new Intent(M_Straight.this, Pdf.class));
            //___________________Ads____________________________
            StartAppAd.showAd(M_Straight.this);
            //___________________Ads____________________________
        });

        pdf10.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/18IR4WQDOIBHafYc1IcehRPUVqv-FAIXk/view?usp=sharing";
            startActivity(new Intent(M_Straight.this, Pdf.class));

        });

        pdf11.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/18JZaTOjpprromD3jEopM2vq2FmBHxqTL/view?usp=sharing";
            startActivity(new Intent(M_Straight.this, Pdf.class));
            //___________________Ads____________________________
            StartAppAd.showAd(M_Straight.this);
            //___________________Ads____________________________
        });

        pdf12.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/18K-sliVQuFuEdCzK7Ltd2-gnRIIVwGs-/view?usp=sharing";
            startActivity(new Intent(M_Straight.this, Pdf.class));

        });

        pdf13.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/18PlzKw7rqbaQ_2xN37Uy5I5vqZRCfaAH/view?usp=sharing";
            startActivity(new Intent(M_Straight.this, Pdf.class));
            //___________________Ads____________________________
            StartAppAd.showAd(M_Straight.this);
            //___________________Ads____________________________
        });

        pdf14.setOnClickListener(v -> {
            Pdf.PDF_URL = "https://drive.google.com/file/d/18YOLtY-Zp4dNEKvgt6rarGF3xkuHouQP/view?usp=sharing";
            startActivity(new Intent(M_Straight.this, Pdf.class));

        });











    }
}