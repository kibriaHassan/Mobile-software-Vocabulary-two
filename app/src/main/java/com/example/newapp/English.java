package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.startapp.sdk.adsbase.StartAppAd;
import com.startapp.sdk.adsbase.StartAppSDK;

public class English extends AppCompatActivity {


    TextView textMarquee1;
    Button Translation,Speaking,Grammar;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_english);

        //___________________Ads____________________________
        StartAppSDK.setTestAdsEnabled(true);
        StartAppAd.disableSplash();
        //___________________Ads____________________________


        textMarquee1=findViewById(R.id.marquee1);
        textMarquee1.setSelected(true);

        //_______________________________________________


        Translation=findViewById(R.id.translation);
        Speaking=findViewById(R.id.Speaking);
        Grammar=findViewById(R.id.Grammar);


        Translation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(English.this,Translation.class);
                startActivity(intent);



            }
        });


        Speaking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(English.this,Speaking.class);
                startActivity(intent);


            }
        });



        Grammar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(English.this,Grammar.class);
                startActivity(intent);



            }
        });


        //_____________________________________________________


    }
}