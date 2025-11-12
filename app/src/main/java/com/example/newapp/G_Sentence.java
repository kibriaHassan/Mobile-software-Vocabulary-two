package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.startapp.sdk.adsbase.StartAppAd;
import com.startapp.sdk.adsbase.StartAppSDK;

import soup.neumorphism.NeumorphButton;

public class G_Sentence extends AppCompatActivity {


    NeumorphButton Sentence,Assertive,Interrogative,Imperative,Optative,Exclamatory;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gsentence);



        Sentence=findViewById(R.id.Sentence);
        Assertive=findViewById(R.id.Assertive);
        Interrogative=findViewById(R.id.Interrogative);
        Imperative=findViewById(R.id.Imperative);
        Optative=findViewById(R.id.Optative);
        Exclamatory=findViewById(R.id.Exclamatory);



        Sentence.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(G_Sentence.this,G_SSentence.class);
                startActivity(intent);

            }
        });



        Assertive.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(G_Sentence.this,G_Assertive.class);
                startActivity(intent);

            }
        });



        Interrogative.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(G_Sentence.this,G_Interrogative.class);
                startActivity(intent);

            }
        });



        Imperative.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(G_Sentence.this,G_Imperative.class);
                startActivity(intent);

            }
        });



        Optative.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(G_Sentence.this,G_Optative.class);
                startActivity(intent);

            }
        });



        Exclamatory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(G_Sentence.this,G_Exclamatory.class);
                startActivity(intent);

            }
        });






    }
}