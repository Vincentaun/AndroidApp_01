package com.example.celsiusfahrenheit;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

//    public void Cal_fah(View view)
//    {
//        EditText input_celsius = findViewById(R.id.Celsius) ;
//        TextView output_fahrenheit = findViewById(R.id.result_fahrenheit) ;
//
//        double celsius = Double.parseDouble(input_celsius.getText().toString()) ;
//        double fahrenheit = (celsius * 9.0) / 5.0 + 32 ;
//
//        output_fahrenheit.setText("Fahrenheit : " + String.format("%.2f",fahrenheit));
//    }

    public void Cal_cel(View view)
    {
        try
        {
            EditText input_fahrenheit = findViewById(R.id.Fahrenheit_input) ;
            double fahrenheit1 = Double.parseDouble(input_fahrenheit.getText().toString()) ;
            double celsius1 = ((fahrenheit1 - 32) * 5) / 9 ;
            TextView output_celsius = findViewById(R.id.result_celsius) ;
            output_celsius.setText("Celsius : " + String.format("%.2f", celsius1)) ;
        }
        catch (Exception e)
        {
            TextView output_celsius = findViewById(R.id.result_celsius) ;
            output_celsius.setText("") ;
        }

        try
        {
            EditText input_celsius = findViewById(R.id.Celsius) ;
            TextView output_fahrenheit = findViewById(R.id.result_fahrenheit) ;

            double celsius2 = Double.parseDouble(input_celsius.getText().toString()) ;
            double fahrenheit2 = (celsius2 * 9.0) / 5.0 + 32 ;

            output_fahrenheit.setText("Fahrenheit : " + String.format("%.2f",fahrenheit2));
        }
        catch(Exception e)
        {
            TextView output_fahrenheit = findViewById(R.id.result_fahrenheit) ;
            output_fahrenheit.setText("") ;
        }
    }

    public void reset(View view)
    {
        TextView output_reset = findViewById(R.id.result_celsius) ;
        TextView output_reset2 = findViewById(R.id.result_fahrenheit) ;
        output_reset2.setText("") ;
        output_reset.setText("") ;
    }
}