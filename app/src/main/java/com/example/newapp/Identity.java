package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.startapp.sdk.adsbase.StartAppAd;
import com.startapp.sdk.adsbase.StartAppSDK;

import soup.neumorphism.NeumorphButton;

public class Identity extends AppCompatActivity {


    NeumorphButton Start,Self,Instructional,Common,Hotel,Manual,Love,Meeting,Presentational;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_identity);
//___________________Ads____________________________
        StartAppSDK.setTestAdsEnabled(true);
        StartAppAd.disableSplash();
        //___________________Ads____________________________

        Start=findViewById(R.id.Start1);
        Self=findViewById(R.id.Self);
        Instructional=findViewById(R.id.Instructional);
        Common=findViewById(R.id.Common);
        Hotel=findViewById(R.id.Hotel);
        Manual=findViewById(R.id.Manual);
        Love=findViewById(R.id.Love);
       Meeting=findViewById(R.id.Meeting);
        Presentational=findViewById(R.id.Presentational);


        Start.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Identity.this,Start.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Identity.this);
                //___________________Ads____________________________
            }
        });


        Self.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Identity.this,Self.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Identity.this);
                //___________________Ads____________________________
            }
        });


       Instructional.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Identity.this,Instructional.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Identity.this);
                //___________________Ads____________________________
            }
        });


        Common.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Identity.this,Common.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Identity.this);
                //___________________Ads____________________________
            }
        });



        Hotel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Identity.this,Hotel.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Identity.this);
                //___________________Ads____________________________
            }
        });

        Manual.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Identity.this,Manual.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Identity.this);
                //___________________Ads____________________________
            }
        });


        Love.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Identity.this,Love.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Identity.this);
                //___________________Ads____________________________
            }
        });


        Meeting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Identity.this,Meeting.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Identity.this);
                //___________________Ads____________________________
            }
        });


        Presentational.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Identity.this,Presentational.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(Identity.this);
                //___________________Ads____________________________
            }
        });














    }
}