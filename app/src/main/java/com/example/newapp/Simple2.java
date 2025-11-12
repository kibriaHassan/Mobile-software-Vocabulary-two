package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.startapp.sdk.adsbase.StartAppAd;
import com.startapp.sdk.adsbase.StartAppSDK;

import soup.neumorphism.NeumorphButton;

public class Simple2 extends AppCompatActivity {


    NeumorphButton class31,class32,class33,class34,class35;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_simple2);



        //___________________Ads____________________________
        StartAppSDK.setTestAdsEnabled(true);
        StartAppAd.disableSplash();
        //___________________Ads____________________________

        class31=findViewById(R.id.class31);
        class32=findViewById(R.id.class32);
        class33=findViewById(R.id.class33);
        class34=findViewById(R.id.class34);
        class35=findViewById(R.id.class35);




        class31.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(Simple2.this,Class31.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Simple2.this);
                //___________________Ads____________________________

            }
        });



        class32.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(Simple2.this,Class32.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Simple2.this);
                //___________________Ads____________________________


            }
        });



        class33.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Simple2.this,Class33.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Simple2.this);
                //___________________Ads____________________________

            }
        });



        class34.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Simple2.this,Class34.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Simple2.this);
                //___________________Ads____________________________


            }
        });


        class35.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Simple2.this,Class35.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Simple2.this);
                //___________________Ads____________________________

            }
        });





    }
}