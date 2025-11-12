package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.startapp.sdk.adsbase.StartAppAd;
import com.startapp.sdk.adsbase.StartAppSDK;

import soup.neumorphism.NeumorphButton;

public class Hsc extends AppCompatActivity {


    NeumorphButton Physics,Chemistery,Mathematics,ICT,Biology;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hsc);
        //___________________Ads____________________________
        StartAppSDK.setTestAdsEnabled(true);
        StartAppAd.disableSplash();
        //___________________Ads____________________________


        Physics=findViewById(R.id.Physics);
        Chemistery=findViewById(R.id.Chemistery);
        Mathematics=findViewById(R.id.Mathematics);
        ICT=findViewById(R.id.ICT);
        Biology=findViewById(R.id.Biology);


        Physics.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(Hsc.this,H_physics.class);
                startActivity(intent);


            }
        });

        Chemistery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(Hsc.this,H_chemistery.class);
                startActivity(intent);


            }
        });

        Mathematics.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(Hsc.this,H_mathematics.class);
                startActivity(intent);

            }
        });

        ICT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(Hsc.this,H_ICT.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Hsc.this);
                //___________________Ads____________________________
            }
        });

        Biology.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(Hsc.this,H_biology.class);
                startActivity(intent);

            }
        });



        //================================================









    }
}