package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.startapp.sdk.adsbase.StartAppAd;
import com.startapp.sdk.adsbase.StartAppSDK;

import soup.neumorphism.NeumorphButton;

public class H_physics extends AppCompatActivity {

    NeumorphButton Measurement,Vector,Dynamics,Newtonian,Power,Gravity,Structural,Periodic,Wave,Ideal_gas,Thermodynamics,Static_electricity,Current_electricity,Magnetic_effect,Electromagnetic,Geometric_optics,Physical_optics,Indroduction,Atomic,Semiconductor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hphysics);

        //___________________Ads____________________________
        StartAppSDK.setTestAdsEnabled(true);
        StartAppAd.disableSplash();
        //___________________Ads____________________________
        Measurement=findViewById(R.id.Measurement);
        Vector=findViewById(R.id.Vector);
        Dynamics=findViewById(R.id.Dynamics);
        Newtonian=findViewById(R.id.Newtonian);
        Power=findViewById(R.id.Power);
        Gravity=findViewById(R.id.Gravity);
        Structural=findViewById(R.id.Structural);
        Periodic=findViewById(R.id.Periodic);
        Wave=findViewById(R.id.Wave);
        Ideal_gas=findViewById(R.id.Ideal_gas);
        Thermodynamics=findViewById(R.id.Thermodynamics);
        Static_electricity=findViewById(R.id.Static_electricity);
        Current_electricity=findViewById(R.id.Current_electricity);
        Magnetic_effect=findViewById(R.id.Magnetic_effect);
        Electromagnetic=findViewById(R.id.Electromagnetic);
        Geometric_optics=findViewById(R.id.Geometric_optics);
        Physical_optics=findViewById(R.id.Physical_optics);
        Indroduction=findViewById(R.id.Indroduction);
        Atomic=findViewById(R.id.Atomic);
        Semiconductor=findViewById(R.id.Semiconductor);




        Measurement.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_physics.this,P_Measurement.class);
                startActivity(intent);

                //___________________Ads____________________________
                StartAppAd.showAd(H_physics.this);
                //___________________Ads____________________________

            }
        });



        Vector.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_physics.this,P_Vector.class);
                startActivity(intent);


                //___________________Ads____________________________
                StartAppAd.showAd(H_physics.this);
                //___________________Ads____________________________
            }
        });



        Dynamics.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_physics.this,P_Dynamics.class);
                startActivity(intent);

                //___________________Ads____________________________
                StartAppAd.showAd(H_physics.this);
                //___________________Ads____________________________

            }
        });



        Newtonian.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_physics.this,P_Newtonian.class);
                startActivity(intent);

                //___________________Ads____________________________
                StartAppAd.showAd(H_physics.this);
                //___________________Ads____________________________

            }
        });



        Power.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_physics.this,P_Power.class);
                startActivity(intent);

                //___________________Ads____________________________
                StartAppAd.showAd(H_physics.this);
                //___________________Ads____________________________

            }
        });



        Gravity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_physics.this,P_Gravity.class);
                startActivity(intent);

                //___________________Ads____________________________
                StartAppAd.showAd(H_physics.this);
                //___________________Ads____________________________

            }
        });



        Structural.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_physics.this,P_Structural.class);
                startActivity(intent);

                //___________________Ads____________________________
                StartAppAd.showAd(H_physics.this);
                //___________________Ads____________________________

            }
        });



        Periodic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_physics.this,P_Periodic.class);
                startActivity(intent);

                //___________________Ads____________________________
                StartAppAd.showAd(H_physics.this);
                //___________________Ads____________________________

            }
        });



        Wave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_physics.this,P_Wave.class);
                startActivity(intent);


                //___________________Ads____________________________
                StartAppAd.showAd(H_physics.this);
                //___________________Ads____________________________
            }
        });



        Ideal_gas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_physics.this,P_Ideal_Gas.class);
                startActivity(intent);

                //___________________Ads____________________________
                StartAppAd.showAd(H_physics.this);
                //___________________Ads____________________________

            }
        });






        Thermodynamics.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_physics.this,P_Themodynamics.class);
                startActivity(intent);


                //___________________Ads____________________________
                StartAppAd.showAd(H_physics.this);
                //___________________Ads____________________________
            }
        });



        Static_electricity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_physics.this,P_Static_electricity.class);
                startActivity(intent);

                //___________________Ads____________________________
                StartAppAd.showAd(H_physics.this);
                //___________________Ads____________________________

            }
        });



        Current_electricity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_physics.this,p_Current_electicity.class);
                startActivity(intent);


                //___________________Ads____________________________
                StartAppAd.showAd(H_physics.this);
                //___________________Ads____________________________
            }
        });



        Magnetic_effect.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_physics.this,P_Magnetic_effect.class);
                startActivity(intent);

                //___________________Ads____________________________
                StartAppAd.showAd(H_physics.this);
                //___________________Ads____________________________

            }
        });



        Electromagnetic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_physics.this,P_Electromagnetic.class);
                startActivity(intent);


                //___________________Ads____________________________
                StartAppAd.showAd(H_physics.this);
                //___________________Ads____________________________
            }
        });



        Geometric_optics.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_physics.this,P_Geometric_optics.class);
                startActivity(intent);

                //___________________Ads____________________________
                StartAppAd.showAd(H_physics.this);
                //___________________Ads____________________________

            }
        });



        Physical_optics.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_physics.this,P_Physical_optics.class);
                startActivity(intent);

                //___________________Ads____________________________
                StartAppAd.showAd(H_physics.this);
                //___________________Ads____________________________

            }
        });



        Indroduction.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_physics.this,P_Indroduction.class);
                startActivity(intent);


                //___________________Ads____________________________
                StartAppAd.showAd(H_physics.this);
                //___________________Ads____________________________
            }
        });



        Atomic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_physics.this,P_Atomic_model.class);
                startActivity(intent);

                //___________________Ads____________________________
                StartAppAd.showAd(H_physics.this);
                //___________________Ads____________________________

            }
        });



        Semiconductor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(H_physics.this,P_Semiconductor.class);
                startActivity(intent);

                //___________________Ads____________________________
                StartAppAd.showAd(H_physics.this);
                //___________________Ads____________________________

            }
        });
        


    }
}