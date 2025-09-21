package com.example.final_project;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class back extends AppCompatActivity implements View.OnClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_back);
    }

    @Override
    public void onClick(View v) {
        if(v.getId() == R.id.back_MainPage)
        {
            Intent i = new Intent(getApplicationContext(), Main_Page.class) ;
            startActivity(i) ;
        }
    }
}