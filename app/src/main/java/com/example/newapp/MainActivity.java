package com.example.newapp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.models.SlideModel;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.material.navigation.NavigationView;
import com.startapp.sdk.adsbase.StartAppAd;
import com.startapp.sdk.adsbase.StartAppSDK;

import java.util.ArrayList;

import soup.neumorphism.NeumorphButton;
import soup.neumorphism.NeumorphCardView;

public class MainActivity extends AppCompatActivity {

    DrawerLayout drawerLayout;
    NavigationView navigationView;
    ActionBarDrawerToggle toggle;
    ImageView imageMenu;

    ImageSlider imageSlider;
    TextView textMarquee;
    Button hsc,ssc,english,soueces,admission,medical;
    NeumorphButton neumor;
    //=================================


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        //___________________Ads____________________________
        StartAppSDK.setTestAdsEnabled(true);
        StartAppAd.disableSplash();
        //___________________Ads____________________________

        // Navagation Drawar------------------------------
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_View);
        imageMenu = findViewById(R.id.imageMenu);

        toggle = new ActionBarDrawerToggle(MainActivity.this, drawerLayout, R.string.open, R.string.close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
        //getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // Drawar click event
        // Drawer item Click event ------
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {

                switch (item.getItemId()) {
                    case R.id.mHome:
                        Toast.makeText(MainActivity.this, "Clicked", Toast.LENGTH_SHORT).show();
                        drawerLayout.closeDrawers();
                        break;

                    case R.id.mShare:
                        Class<BlankFragment> fragmentClass = BlankFragment.class;
                        Intent intent = new Intent(Intent.ACTION_SEND);
                        intent.setType("text/plain");
                        String Body = "Download this App";
                        String Sub = "http://play.google.com";
                        intent.putExtra(Intent.EXTRA_TEXT,Body);
                        intent.putExtra(Intent.EXTRA_TEXT,Sub);
                        startActivity(Intent.createChooser(intent,"Share using"));
                        break;

                    case R.id.mRate:
                        Uri ur = Uri.parse("https://play.google.com/store/apps/details?id=" + getApplicationContext().getPackageName());
                        Intent y = new Intent(Intent.ACTION_VIEW, ur);
                        try {
                            startActivity(y);
                        } catch (Exception e) {
                            e.printStackTrace();

                        }
                        break;

                    case R.id.shareapp:

                        Intent intent2 = new Intent(Intent.ACTION_SEND);
                        intent2.setType("text/plain");
                        String Body2 = "Download this App";
                        String Sub2 = "http://play.google.com";
                        intent2.putExtra(Intent.EXTRA_TEXT,Body2);
                        intent2.putExtra(Intent.EXTRA_TEXT,Sub2);
                        startActivity(Intent.createChooser(intent2,"Share using"));
                        break;

                }

                return false;
            }
        });
        //------------------------------

        // ------------------------
        // App Bar Click Event
        imageMenu = findViewById(R.id.imageMenu);

        imageMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Code Here
                drawerLayout.openDrawer(GravityCompat.START);
            }
        });


        // ------------------------



        imageSlider=findViewById(R.id.image_slider);


        ArrayList<SlideModel> arrayList =new ArrayList<>();

        arrayList.add(new SlideModel(R.drawable.education, ScaleTypes.FIT));
        arrayList.add(new SlideModel(R.drawable.education1, ScaleTypes.FIT));
        arrayList.add(new SlideModel(R.drawable.education2, ScaleTypes.FIT));

        imageSlider.setImageList(arrayList);




        //________________________________________



        textMarquee=findViewById(R.id.marquee);
        textMarquee.setSelected(true);




        //__________________________________________


        hsc=findViewById(R.id.HSC);

        english=findViewById(R.id.english);
        admission=findViewById(R.id.admission);


        neumor = findViewById(R.id.neumor);


        hsc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(MainActivity.this,Hsc.class);
                startActivity(intent);



            }
        });



        english.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(MainActivity.this,English.class);
                startActivity(intent);
            }
        });




        admission.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(MainActivity.this,Admission.class);
                startActivity(intent);





            }
        });




        neumor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity.this,Online_ctivity.class);
                startActivity(intent);
            }
        });

    }
    @Override
    public void onBackPressed() {
        // super.onBackPressed();

        new AlertDialog.Builder(MainActivity.this)
                .setTitle("Confrom Exit.....!!")
                .setMessage("Do You Really Want To Exit\nthis app?")
                .setIcon(R.drawable.ic_baseline_circle_notifications_24)
                .setCancelable(false)
                .setNegativeButton("No thanks", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {

                    }
                })
                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        finishAndRemoveTask();
                    }
                })
                .show();

    }
}