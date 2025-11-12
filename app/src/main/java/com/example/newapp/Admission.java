package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.startapp.sdk.adsbase.StartAppAd;
import com.startapp.sdk.adsbase.StartAppSDK;

import soup.neumorphism.NeumorphButton;

public class Admission extends AppCompatActivity {


    NeumorphButton DU,CU,RU,JU,BUET,GST,MD,ENG;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admission);

        //___________________Ads____________________________
        StartAppSDK.setTestAdsEnabled(true);
        StartAppAd.disableSplash();
        //___________________Ads____________________________
        DU=findViewById(R.id.DU);


        JU=findViewById(R.id.JU);

        BUET=findViewById(R.id.BUET);

        ENG=findViewById(R.id.Eng);


        DU.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Admission.this,A_DU_university.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Admission.this);
                //___________________Ads____________________________
            }
        });




        JU.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Admission.this,A_JU_university.class);
                startActivity(intent);
                 //___________________Ads____________________________
                StartAppAd.showAd(Admission.this);
                //___________________Ads____________________________
            }
        });




        BUET.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Admission.this,A_BUET_university.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Admission.this);
                //___________________Ads____________________________
            }
        });







        ENG.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Admission.this,A_ENG_university.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Admission.this);
                //___________________Ads____________________________
            }
        });






    }
}