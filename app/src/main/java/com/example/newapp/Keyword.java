package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.startapp.sdk.adsbase.StartAppAd;
import com.startapp.sdk.adsbase.StartAppSDK;

import soup.neumorphism.NeumorphButton;

public class Keyword extends AppCompatActivity {



    NeumorphButton WordA,WordB,WordC,WordD,WordE,WordF,WordG,WordH,WordI,WordJ,WordK,WordL,WordM,WordN,WordO,WordP,WordQ,WordR,WordS,WordT,WordU,WordV,WordW,WordY;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_keyword);


        //___________________Ads____________________________
        StartAppSDK.setTestAdsEnabled(true);
        StartAppAd.disableSplash();
        //___________________Ads____________________________
        WordA=findViewById(R.id.Word1);
        WordB=findViewById(R.id.Word2);
        WordC=findViewById(R.id.Word3);
        WordD=findViewById(R.id.Word4);
        WordE=findViewById(R.id.Word5);
        WordF=findViewById(R.id.Word6);
        WordG=findViewById(R.id.Word7);
        WordH=findViewById(R.id.Word8);
        WordI=findViewById(R.id.Word9);
        WordJ=findViewById(R.id.Word10);
        WordK=findViewById(R.id.Word11);
        WordL=findViewById(R.id.Word12);
        WordM=findViewById(R.id.Word13);
        WordN=findViewById(R.id.Word14);
        WordO=findViewById(R.id.Word15);
        WordP=findViewById(R.id.Word16);
        WordQ=findViewById(R.id.Word17);
        WordR=findViewById(R.id.Word18);
        WordS=findViewById(R.id.Word19);
        WordT=findViewById(R.id.Word20);
        WordU=findViewById(R.id.Word21);
        WordV=findViewById(R.id.Word22);
        WordW=findViewById(R.id.Word23);
        WordY=findViewById(R.id.Word24);


        WordA.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Keyword.this,WordA.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________

            }
        });


        WordB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(Keyword.this,WordB.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________

            }
        });

        WordC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Keyword.this,WordC.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________
            }
        });

        WordD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Keyword.this,WordD.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________
            }
        });

        WordE.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Keyword.this,WordE.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________
            }
        });

        WordF.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Keyword.this,WordF.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________
            }
        });

        WordG.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Keyword.this,WordG.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________
            }
        });

        WordH.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Keyword.this,WordH.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________
            }
        });

        WordI.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Keyword.this,WordI.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________
            }
        });

        WordJ.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Keyword.this,WordJ.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________
            }
        });

        WordK.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Keyword.this,WordK.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________
            }
        });

        WordL.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Keyword.this,WordL.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________
            }
        });

        WordM.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Keyword.this,WordM.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________
            }
        });

        WordN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Keyword.this,WordN.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________
            }
        });

        WordO.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Keyword.this,WordO.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________
            }
        });

        WordP.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Keyword.this,WordP.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________
            }
        });

        WordQ.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Keyword.this,WordQ.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________
            }
        });

        WordR.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Keyword.this,WordR.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________
            }
        });

        WordS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Keyword.this,WordS.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________
            }
        });

        WordT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Keyword.this,WordT.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________
            }
        });

        WordU.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Keyword.this,WordU.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________
            }
        });

        WordV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Keyword.this,WordV.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________
            }
        });

        WordW.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(Keyword.this,WordW.class);
                startActivity(intent);

//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________
            }
        });

        WordY.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(Keyword.this,WordY.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Keyword.this);
                //___________________Ads____________________________

            }
        });






    }
}