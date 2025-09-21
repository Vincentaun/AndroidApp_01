package com.example.final_project;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class Main_Page extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_page);
    }

    public void onClick_to_BombiPassword(View view)
    {
        Intent intent = new Intent(getApplicationContext(), Bombi_password.class) ;
        startActivity(intent) ;
    }

    public void onClick_to_convertCM2_PIN(View view)
    {
        Intent intent = new Intent(getApplicationContext(), cm2_to_pin.class) ;
        startActivity(intent) ;
    }

    public void onClick_to_RandomDraw(View view)
    {
        Intent intent = new Intent(getApplicationContext(), bundle_to_RandomDraw.class) ;
        startActivity(intent) ;
    }

    public void onClick_to_magical_switching_page(View view)
    {
        Intent intent = new Intent(getApplicationContext(), magical_switching_page.class) ;
        startActivity(intent) ;
    }
}