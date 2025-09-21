package com.example.final_project;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import java.text.DecimalFormat;
import java.text.MessageFormat;
import java.text.NumberFormat;
import java.util.Random;

public class Bombi_password extends AppCompatActivity implements View.OnClickListener {


    TextView show_scale ;
    EditText boom_number ;

    public int random()
    {
        Random random = new Random() ;
        return random.nextInt(100);
    }
    int password = random() ;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bombi_password) ;
        TextView countDown = findViewById(R.id.countDown) ;
        ImageButton back_MainPage = findViewById(R.id.back_MainPage) ;
        Button boom_enter = findViewById(R.id.boom_enter) ;
        boom_number = findViewById(R.id.Boom_number) ;
        show_scale = findViewById(R.id.show_scale) ;
        back_MainPage.setOnClickListener(this) ;
        boom_enter.setOnClickListener(this) ;

        new CountDownTimer(60000, 1000)
        {

            @Override
            public void onTick(long millisUntilFinished) {
                NumberFormat f = new DecimalFormat("00");
                long hour = (millisUntilFinished / 3600000) % 24;
                long min = (millisUntilFinished / 60000) % 60;
                long sec = (millisUntilFinished / 1000) % 60;
                String userInputText = boom_number.getText().toString();
                if (!userInputText.isEmpty()) {
                    try {
                        int user_input = Integer.parseInt(userInputText);
                        if (user_input != password) {
                            countDown.setText(MessageFormat.format("{0}:{1}:{2}", f.format(hour), f.format(min), f.format(sec)));
                        } else {
                            cancel();
                            Toast.makeText(Bombi_password.this, "Defusing successful ! Close in 5 seconds", Toast.LENGTH_LONG).show() ;
                            wait(5000);
                            finish() ;
                        }
                    } catch (NumberFormatException e) {
                        // Handle non-numeric input here, perhaps show a toast message
                        Toast.makeText(Bombi_password.this, "Invalid input!", Toast.LENGTH_SHORT).show();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }

            @Override
            public void onFinish() {
                countDown.setText(R.string._00_00_00);
            }
        }.start() ;
    }


    int lower_limit = 0 ; int upper_limit = 100 ;
    public void guess_password(int user_input)
    {
        if(user_input != password)
        {
            if(user_input >= 0 && user_input <= 100)
            {
                if(user_input < password)
                {
                    lower_limit = Math.max(user_input, lower_limit) ;
                }
                else
                {
                    upper_limit = Math.min(user_input, upper_limit) ;
                }
                show_scale.setText(MessageFormat.format("{0}-{1}", lower_limit, upper_limit)) ;
                boom_number.setText("") ;
                Toast.makeText(Bombi_password.this, "HURRY UP !", Toast.LENGTH_SHORT).show() ;
            }
            else
            {
                show_scale.setText(R.string._0_100);
                Toast.makeText(Bombi_password.this, "Out Of Range !", Toast.LENGTH_SHORT).show() ;
            }
        }
    }


    @Override
    public void onClick(View v) {
        if(v.getId() == R.id.back_MainPage)
        {
            Intent i = new Intent(getApplicationContext(), Main_Page.class) ;
            startActivity(i) ;
            finish() ;
        }
        else if(v.getId() == R.id.boom_enter)
        {
            int user_input = Integer.parseInt(boom_number.getText().toString()) ;
            guess_password(user_input) ;
        }
    }
}