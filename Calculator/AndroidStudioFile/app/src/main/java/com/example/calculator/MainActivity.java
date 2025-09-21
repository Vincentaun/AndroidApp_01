package com.example.calculator;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void cal(View view)
    {
        TextView display = findViewById(R.id.display) ;
        TextView equation = findViewById(R.id.equation) ;

        Button AC = findViewById(R.id.AC) ;
        Button percent = findViewById(R.id.percent) ;
        Button delete = findViewById(R.id.delete) ;
        Button division = findViewById(R.id.division) ;
        Button no1 = findViewById(R.id.No1) ;
        Button no2 = findViewById(R.id.No2) ;
        Button no3 = findViewById(R.id.No3) ;
        Button multiplication = findViewById(R.id.multiplication) ;
        Button no4 = findViewById(R.id.No4) ;
        Button no5 = findViewById(R.id.No5) ;
        Button no6 = findViewById(R.id.No6) ;
        Button subtraction = findViewById(R.id.subtraction) ;
        Button no7 = findViewById(R.id.No7) ;
        Button no8 = findViewById(R.id.No8) ;
        Button no9 = findViewById(R.id.No9) ;
        Button addition = findViewById(R.id.addition) ;
        Button no00 = findViewById(R.id.No00) ;
        Button no0 = findViewById(R.id.No0) ;
        Button dot = findViewById(R.id.dot) ;
        Button equal = findViewById(R.id.equal) ;

        Button button = (Button) view ;
        String str_equation = button.getText().toString() ;
        String connection = equation.getText().toString() ;


        if(str_equation.equals("AC"))
        {
            display.setText("0") ;
            equation.setText("") ;
            return ;
        }

        if(str_equation.equals("="))
        {
            equation.setText(display.getText()) ;
            return ;
        }

        if(str_equation.equals("x"))
        {
            connection = connection.substring(0,connection.length() - 1) ;
        }
        else
        {
            connection += str_equation ;
        }
        equation.setText(connection) ;

        String finalResult = getResult(connection) ;
        if(!finalResult.equals("Error"))
        {
            display.setText(finalResult) ;
        }

    }

    String getResult(String data)
    {
        try
        {
            Context context = Context.enter() ;
            context.setOptimizationLevel(-1);
            Scriptable scriptable = context.initStandardObjects() ;
            String finalResult = context.evaluateString(scriptable, data , "Javascript", 1, null).toString() ;
            if(finalResult.endsWith(".0"))
            {
                finalResult = finalResult.replace(".0", "") ;
            }
            return finalResult ;
        }
        catch(Exception e)
        {
            return("Error") ;
        }
    }
}