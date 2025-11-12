package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.startapp.sdk.adsbase.StartAppAd;
import com.startapp.sdk.adsbase.StartAppSDK;

import soup.neumorphism.NeumorphButton;

public class G_Parts_of_speech extends AppCompatActivity {


    NeumorphButton Parts,Noun,Pronoun,Adjective,Verb,Adverb,Preposition,Conjunction,Interjection;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gparts_of_speech);

        //___________________Ads____________________________
        StartAppSDK.setTestAdsEnabled(true);
        StartAppAd.disableSplash();
        //___________________Ads____________________________

        Parts=findViewById(R.id.Parts);
        Noun=findViewById(R.id.Noun);
        Pronoun=findViewById(R.id.Pronoun);
        Adjective=findViewById(R.id.Adjective);
        Verb=findViewById(R.id.Verb);
        Adverb=findViewById(R.id.Adverb);
        Preposition=findViewById(R.id.Preposition);
        Conjunction=findViewById(R.id.Conjunction);
        Interjection=findViewById(R.id.Interjection);





        Parts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(G_Parts_of_speech.this,G_Parts.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(G_Parts_of_speech.this);
                //___________________Ads____________________________

            }
        });




        Noun.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(G_Parts_of_speech.this,G_P_Noun.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(G_Parts_of_speech.this);
                //___________________Ads____________________________

            }
        });




        Pronoun.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(G_Parts_of_speech.this,G_P_Pronoun.class);
                startActivity(intent);

//___________________Ads____________________________
                StartAppAd.showAd(G_Parts_of_speech.this);
                //___________________Ads____________________________
            }
        });




        Adjective.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(G_Parts_of_speech.this,G_P_Adjective.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(G_Parts_of_speech.this);
                //___________________Ads____________________________

            }
        });




        Verb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(G_Parts_of_speech.this,G_P_Verb.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(G_Parts_of_speech.this);
                //___________________Ads____________________________

            }
        });




        Adverb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(G_Parts_of_speech.this,G_P_Adverb.class);
                startActivity(intent);

//___________________Ads____________________________
                StartAppAd.showAd(G_Parts_of_speech.this);
                //___________________Ads____________________________
            }
        });




        Preposition.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(G_Parts_of_speech.this,G_P_Preposition.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(G_Parts_of_speech.this);
                //___________________Ads____________________________

            }
        });




        Conjunction.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(G_Parts_of_speech.this,G_P_Conjunction.class);
                startActivity(intent);
//___________________Ads____________________________
                StartAppAd.showAd(G_Parts_of_speech.this);
                //___________________Ads____________________________

            }
        });




        Interjection.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(G_Parts_of_speech.this,G_P_Interjection.class);
                startActivity(intent);

//___________________Ads____________________________
                StartAppAd.showAd(G_Parts_of_speech.this);
                //___________________Ads____________________________
            }
        });












    }
}