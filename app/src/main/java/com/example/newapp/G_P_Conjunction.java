package com.example.newapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import com.startapp.sdk.adsbase.StartAppAd;
import com.startapp.sdk.adsbase.StartAppSDK;

public class G_P_Conjunction extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gp_conjunction);

        //___________________Ads____________________________
        StartAppSDK.setTestAdsEnabled(true);
        StartAppAd.disableSplash();
        //___________________Ads____________________________


    }
}