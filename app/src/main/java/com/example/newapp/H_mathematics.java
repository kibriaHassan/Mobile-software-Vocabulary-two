package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.startapp.sdk.adsbase.StartAppAd;
import com.startapp.sdk.adsbase.StartAppSDK;

import soup.neumorphism.NeumorphButton;

public class H_mathematics extends AppCompatActivity {


    NeumorphButton Matrix,Vectors,Straight,Circles,Permutations,Trigono_ratios,Trigono_angles,Functions,Differentiation,Integration,Real_numbers,Linear_programming,Complex_numbers,Polynomials,Binomial,Conics,Trigono_functions,Statics,Motion,Probability;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hmathematics);
        //___________________Ads____________________________
        StartAppSDK.setTestAdsEnabled(true);
        StartAppAd.disableSplash();
        //___________________Ads____________________________
        Matrix=findViewById(R.id.Matrix);
        Vectors=findViewById(R.id.Vectors);
        Straight=findViewById(R.id.Straight);
        Circles=findViewById(R.id.Circles);
        Permutations=findViewById(R.id.Permutations);
        Trigono_ratios=findViewById(R.id.Trigono_ratios);
        Trigono_angles=findViewById(R.id.Trigono_angles);
        Functions=findViewById(R.id.Functions);
        Differentiation=findViewById(R.id.Differentiation);
        Integration=findViewById(R.id.Integration);
        Real_numbers=findViewById(R.id.Real_numbers);
        Linear_programming=findViewById(R.id.Linear_programming);
        Complex_numbers=findViewById(R.id.Complex_numbers);
        Polynomials=findViewById(R.id.Polynomials);
        Binomial=findViewById(R.id.Binomial);
        Conics=findViewById(R.id.Conics);
        Trigono_functions=findViewById(R.id.Trigono_functions);
        Statics=findViewById(R.id.Statics);
        Motion=findViewById(R.id.Motion);
        Probability=findViewById(R.id.Probability);





        Matrix.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_mathematics.this,M_Matrices.class);
                startActivity(intent);


                //___________________Ads____________________________
                StartAppAd.showAd(H_mathematics.this);
                //___________________Ads____________________________
            }
        });


        Vectors.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_mathematics.this,M_Vectors.class);
                startActivity(intent);


                //___________________Ads____________________________
                StartAppAd.showAd(H_mathematics.this);
                //___________________Ads____________________________
            }
        });


        Straight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_mathematics.this,M_Straight.class);
                startActivity(intent);

                //___________________Ads____________________________
                StartAppAd.showAd(H_mathematics.this);
                //___________________Ads____________________________

            }
        });


        Circles.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_mathematics.this,M_Circles.class);
                startActivity(intent);

                //___________________Ads____________________________
                StartAppAd.showAd(H_mathematics.this);
                //___________________Ads____________________________

            }
        });


        Permutations.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_mathematics.this,M_Parmutations.class);
                startActivity(intent);


                //___________________Ads____________________________
                StartAppAd.showAd(H_mathematics.this);
                //___________________Ads____________________________
            }
        });


        Trigono_ratios.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_mathematics.this,M_Trigonometric_ratios.class);
                startActivity(intent);

                //___________________Ads____________________________
                StartAppAd.showAd(H_mathematics.this);
                //___________________Ads____________________________

            }
        });


        Trigono_angles.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_mathematics.this,M_Trigonometric_angles.class);
                startActivity(intent);


                //___________________Ads____________________________
                StartAppAd.showAd(H_mathematics.this);
                //___________________Ads____________________________
            }
        });


        Functions.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_mathematics.this,M_Functions.class);
                startActivity(intent);

                //___________________Ads____________________________
                StartAppAd.showAd(H_mathematics.this);
                //___________________Ads____________________________

            }
        });


        Differentiation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_mathematics.this,M_Differentiation.class);
                startActivity(intent);


                //___________________Ads____________________________
                StartAppAd.showAd(H_mathematics.this);
                //___________________Ads____________________________
            }
        });


        Integration.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_mathematics.this,M_Integration.class);
                startActivity(intent);


                //___________________Ads____________________________
                StartAppAd.showAd(H_mathematics.this);
                //___________________Ads____________________________
            }
        });


        Real_numbers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_mathematics.this,M_Real_numbers.class);
                startActivity(intent);


                //___________________Ads____________________________
                StartAppAd.showAd(H_mathematics.this);
                //___________________Ads____________________________
            }
        });


        Linear_programming.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_mathematics.this,M_Linear.class);
                startActivity(intent);

                //___________________Ads____________________________
                StartAppAd.showAd(H_mathematics.this);
                //___________________Ads____________________________

            }
        });


        Complex_numbers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_mathematics.this,M_Complex.class);
                startActivity(intent);


                //___________________Ads____________________________
                StartAppAd.showAd(H_mathematics.this);
                //___________________Ads____________________________
            }
        });


        Polynomials.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_mathematics.this,M_Polynomials.class);
                startActivity(intent);

                //___________________Ads____________________________
                StartAppAd.showAd(H_mathematics.this);
                //___________________Ads____________________________

            }
        });


        Binomial.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_mathematics.this,M_Binomial.class);
                startActivity(intent);


                //___________________Ads____________________________
                StartAppAd.showAd(H_mathematics.this);
                //___________________Ads____________________________
            }
        });


        Conics.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_mathematics.this,M_Conics.class);
                startActivity(intent);


                //___________________Ads____________________________
                StartAppAd.showAd(H_mathematics.this);
                //___________________Ads____________________________
            }
        });


        Trigono_functions.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_mathematics.this,M_Trigono_functions.class);
                startActivity(intent);


                //___________________Ads____________________________
                StartAppAd.showAd(H_mathematics.this);
                //___________________Ads____________________________
            }
        });


        Statics.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_mathematics.this,M_Statics.class);
                startActivity(intent);


                //___________________Ads____________________________
                StartAppAd.showAd(H_mathematics.this);
                //___________________Ads____________________________
            }
        });


        Motion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_mathematics.this,M_Motion.class);
                startActivity(intent);

                //___________________Ads____________________________
                StartAppAd.showAd(H_mathematics.this);
                //___________________Ads____________________________

            }
        });


        Probability.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_mathematics.this,M_Probability.class);
                startActivity(intent);

                //___________________Ads____________________________
                StartAppAd.showAd(H_mathematics.this);
                //___________________Ads____________________________

            }
        });







    }
}