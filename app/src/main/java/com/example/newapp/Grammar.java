package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.startapp.sdk.adsbase.StartAppAd;
import com.startapp.sdk.adsbase.StartAppSDK;

import soup.neumorphism.NeumorphButton;

public class Grammar extends AppCompatActivity {



    NeumorphButton Alphabet,Sentence,Parts,Articles,Tense,Preposition,Right,Voice,Transformation,Completing,Narration,Degree,Pronoun,Punctuation,Connector,Special,Proverd;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grammar);
        //___________________Ads____________________________
        StartAppSDK.setTestAdsEnabled(true);
        StartAppAd.disableSplash();
        //___________________Ads____________________________

        Alphabet=findViewById(R.id.Alphabet);
        Sentence=findViewById(R.id.Sentence);
        Parts=findViewById(R.id.Parts);
        Articles=findViewById(R.id.Articles);
        Tense=findViewById(R.id.Tense);
        Preposition=findViewById(R.id.Preposition);
        Right=findViewById(R.id.Right);
        Voice=findViewById(R.id.Voice);
        Transformation=findViewById(R.id.Transformation);
        Completing=findViewById(R.id.Completing);
        Narration=findViewById(R.id.Narration);
        Degree=findViewById(R.id.Degree);
        Pronoun=findViewById(R.id.Pronoun);
        Punctuation=findViewById(R.id.Punctuation);
        Connector=findViewById(R.id.Connector);
        Special=findViewById(R.id.Special);
        Proverd=findViewById(R.id.Proverd);




        Alphabet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Grammar.this,G_Alphabet.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Grammar.this);
                //___________________Ads____________________________
            }
        });



        Sentence.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Grammar.this,G_Sentence.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Grammar.this);
                //___________________Ads____________________________
            }
        });



        Parts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Grammar.this,G_Parts_of_speech.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Grammar.this);
                //___________________Ads____________________________
            }
        });



        Articles.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Grammar.this,G_Articles.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Grammar.this);
                //___________________Ads____________________________
            }
        });



        Tense.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Grammar.this,G_Tense.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Grammar.this);
                //___________________Ads____________________________
            }
        });



        Preposition.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Grammar.this,G_Preposition.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Grammar.this);
                //___________________Ads____________________________
            }
        });



        Right.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Grammar.this,G_Right_form_of_verbs.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Grammar.this);
                //___________________Ads____________________________
            }
        });



        Voice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Grammar.this,G_Voice_Change.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Grammar.this);
                //___________________Ads____________________________
            }
        });



        Transformation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Grammar.this,G_Transformation_of_sentence.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Grammar.this);
                //___________________Ads____________________________
            }
        });



        Completing.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Grammar.this,G_Completing_sentence.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Grammar.this);
                //___________________Ads____________________________
            }
        });



        Narration.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Grammar.this,G_Narration.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Grammar.this);
                //___________________Ads____________________________
            }
        });



        Degree.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Grammar.this,G_Degree.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Grammar.this);
                //___________________Ads____________________________
            }
        });



        Pronoun.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Grammar.this,G_Pronoun_Reference.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Grammar.this);
                //___________________Ads____________________________
            }
        });



        Punctuation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Grammar.this,G_Punctuation.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Grammar.this);
                //___________________Ads____________________________
            }
        });



        Connector.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Grammar.this,G_Sentence_Connector.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Grammar.this);
                //___________________Ads____________________________
            }
        });



        Special.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Grammar.this,G_Special_Words.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Grammar.this);
                //___________________Ads____________________________
            }
        });



        Proverd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Grammar.this,G_Proverd.class);
                startActivity(intent);
                //___________________Ads____________________________
                StartAppAd.showAd(Grammar.this);
                //___________________Ads____________________________
            }
        });






    }
}