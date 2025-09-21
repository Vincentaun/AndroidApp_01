package com.example.final_project;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.text.MessageFormat;
import java.util.Objects;
import java.util.Random;

public class RandomDraw extends AppCompatActivity{

    Button btnSpin;
    ImageView ivWheel;
    CountDownTimer timer;

    TextView show_question , show_luckyNumber, prank_spinner;

    int Upper_limit , Lower_limit ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_random_draw);

        btnSpin = findViewById(R.id.btnSpin);
        ivWheel = findViewById(R.id.luckyWheel);
        show_question = findViewById(R.id.show_question) ;
        show_luckyNumber = findViewById(R.id.show_luckyNumber) ;
        prank_spinner = findViewById(R.id.prank_spinner) ;

        Bundle bundle = this.getIntent().getExtras() ;
        if(bundle != null)
        {
            Upper_limit = Integer.parseInt(Objects.requireNonNull(bundle.getString("Upper_limit"))) ;
            Lower_limit = Integer.parseInt(Objects.requireNonNull(bundle.getString("Lower_limit"))) ;
        }

        Random random = new Random() ;
        int lucky_number = random.nextInt(Upper_limit - Lower_limit) + Lower_limit ;


        btnSpin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(v.getId() == R.id.back_MainPage)
                {
                    Intent i = new Intent(getApplicationContext(), Main_Page.class) ;
                    startActivity(i) ;
                    finish() ;
                }
                btnSpin.setEnabled(false);
                prank_spinner.setText("") ;
                int spin = random.nextInt(20) + 10;
                spin = spin * 4; // because of the 100 divisions, so 360/100 = 3.6 degrees

                timer = new CountDownTimer(spin * 20, 1) {
                    @Override
                    public void onTick(long l) {
                        float rotation = ivWheel.getRotation() + 2;
                        ivWheel.setRotation(rotation);
                    }

                    @Override
                    public void onFinish() {
                        Toast.makeText(RandomDraw.this, R.string.can_you_see_what_number_it_is, Toast.LENGTH_SHORT).show() ;
                        show_question.setText(MessageFormat.format("Your lucky number between {0}-{1} is ", Lower_limit, Upper_limit)) ;
                        prank_spinner.setText(R.string.joke) ;
                        show_luckyNumber.setText(String.valueOf(lucky_number)) ;
                        btnSpin.setEnabled(true);

                    }
                }.start();
            }
        });

    }
}