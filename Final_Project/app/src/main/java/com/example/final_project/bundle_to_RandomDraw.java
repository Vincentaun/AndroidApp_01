package com.example.final_project;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;

public class bundle_to_RandomDraw extends AppCompatActivity implements View.OnClickListener{

    EditText lower_limit , upper_limit ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bundle_to_random_draw);
        lower_limit = findViewById(R.id.Lower_limit) ;
        upper_limit = findViewById(R.id.Upper_limit) ;
    }

    @Override
    public void onClick(View v) {
        if(v.getId() == R.id.back_MainPage)
        {
            Intent i = new Intent(getApplicationContext(), Main_Page.class) ;
            startActivity(i) ;
            finish() ;
        }
        else if(v.getId() == R.id.summit)
        {
            Bundle bundle = new Bundle() ;
            Intent i = new Intent(getApplicationContext(), RandomDraw.class) ;
            lower_limit = findViewById(R.id.Lower_limit) ;
            upper_limit = findViewById(R.id.Upper_limit) ;

            bundle.putString("Upper_limit", upper_limit.getText().toString()) ;
            bundle.putString("Lower_limit", lower_limit.getText().toString()) ;

            i.putExtras(bundle) ;
            startActivity(i) ;
        }
    }
}