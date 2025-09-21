package com.example.bmi;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void on_click(View view)
    {
        EditText weight = findViewById(R.id.weight) ;
        EditText height = findViewById(R.id.height) ;
        TextView output = findViewById(R.id.output_show);
        TextView recommend = findViewById(R.id.Recommend) ;
        RadioGroup rg = findViewById(R.id.RG) ;
        RadioButton rb_cm = findViewById(R.id.cm) ;
        RadioButton rb_m = findViewById(R.id.m) ;
        EditText name = findViewById(R.id.name) ;
        EditText age = findViewById(R.id.age) ;
        TextView name_output = findViewById(R.id.Name) ;
        TextView age_output = findViewById(R.id.Age) ;

        name_output.setText(name.getText());
        age_output.setText(age.getText().toString() + getString(R.string.y));

        double tmp , w , h = 0;

        if(rg.getCheckedRadioButtonId() == R.id.cm)
        {
            h = Math.pow((Double.parseDouble(height.getText().toString()) / 100.0), 2) ;
        }
        else if(rg.getCheckedRadioButtonId() == R.id.m)
        {
            h = Math.pow((Double.parseDouble(height.getText().toString())), 2) ;
        }

        w = Double.parseDouble(weight.getText().toString())  ;

        tmp = w / h ;

        output.setText(String.format(getString(R.string._2f), tmp)) ;

        if(tmp < 18.5)
        {
            recommend.setText(R.string.you_are_too_skinny);
        }
        else if(tmp < 24)
        {
            recommend.setText(R.string.you_are_normal) ;
        }
        else if(tmp < 27)
        {
            recommend.setText(R.string.you_are_a_bit_fat) ;
        }
        else
        {
            recommend.setText(R.string.you_should_go_to_workout_in_the_gym_right_now) ;
        }
    }

    public void clear(View view)
    {
        TextView output = findViewById(R.id.output_show) ;
        TextView recommend = findViewById(R.id.Recommend) ;
        TextView name_output = findViewById(R.id.Name) ;
        TextView age_output = findViewById(R.id.Age) ;

        output.setText("") ;
        recommend.setText("") ;
        name_output.setText("") ;
        age_output.setText("") ;
    }
}