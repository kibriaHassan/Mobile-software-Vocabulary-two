package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.startapp.sdk.adsbase.StartAppAd;
import com.startapp.sdk.adsbase.StartAppSDK;

import soup.neumorphism.NeumorphButton;

public class Speaking extends AppCompatActivity {


    NeumorphButton Simple1,Simple2,Keyword,Rule,Identity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_speaking);
        //___________________Ads____________________________
        StartAppSDK.setTestAdsEnabled(true);
        StartAppAd.disableSplash();
        //___________________Ads____________________________


        Simple1=findViewById(R.id.Simple1);
        Simple2=findViewById(R.id.Simple2);
        Keyword=findViewById(R.id.Keyword);
        Rule=findViewById(R.id.Rule);
        Identity=findViewById(R.id.Identity);


        Simple1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent intent=new Intent(Speaking.this,Simple1.class);
                startActivity(intent);



            }
        });



        Simple2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {



                Intent intent=new Intent(Speaking.this,Simple2.class);
                startActivity(intent);

            }
        });



        Keyword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {



                Intent intent=new Intent(Speaking.this,Keyword.class);
                startActivity(intent);

            }
        });



        Rule.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {



                Intent intent=new Intent(Speaking.this,Rule.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Speaking.this);
                //___________________Ads____________________________

            }
        });



        Identity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {



                Intent intent=new Intent(Speaking.this,Identity.class);
                startActivity(intent);

            }
        });


    }
}