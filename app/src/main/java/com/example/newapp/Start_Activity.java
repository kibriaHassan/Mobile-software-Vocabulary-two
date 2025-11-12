package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.startapp.sdk.adsbase.StartAppAd;
import com.startapp.sdk.adsbase.StartAppSDK;

public class Start_Activity extends AppCompatActivity {

   Button button4;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_start2);

        //___________________Ads____________________________
        StartAppSDK.setTestAdsEnabled(true);
        StartAppAd.disableSplash();
        //___________________Ads____________________________
      button4 = findViewById(R.id.button4);

      button4.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View view) {

              Intent intent=new Intent(Start_Activity.this,Grammar.class);
              startActivity(intent);

              //___________________Ads____________________________
              StartAppAd.showAd(Start_Activity.this);
              //___________________Ads____________________________
          }
      });


    }
}