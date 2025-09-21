package com.example.final_project;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.text.MessageFormat;

public class cm2_to_pin extends AppCompatActivity implements View.OnClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cm2_to_pin);
        EditText user_input = findViewById(R.id.user_input) ;
        TextView show_result = findViewById(R.id.show_result) ;

        String[] type = {"M2", "Pin"} ;
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                R.layout.drop_down_item,
                type
        );

        AutoCompleteTextView autoCompleteTextView = findViewById(R.id.show_tag) ;
        autoCompleteTextView.setAdapter(adapter) ;

        autoCompleteTextView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if(id == 0 && !user_input.getText().toString().isEmpty()) //input = Pin, calculate to cm
                {
                    double input_pin = Double.parseDouble(user_input.getText().toString()) ;
                    double m = (input_pin * 3.3058 );
                    show_result.setText(MessageFormat.format("M2 : {0, number, #.##}", m));
                }
                else if(id == 1 && !user_input.getText().toString().isEmpty())//input = CM, calculate to Pin
                {
                    double input_M = Double.parseDouble(user_input.getText().toString()) ;
                    double pin = (input_M * 0.3025 );
                    show_result.setText(MessageFormat.format("PIN : {0, number, #.##}", pin)) ;
                }
                Toast.makeText(cm2_to_pin.this, "Covert successful", Toast.LENGTH_SHORT).show() ;
            }
        });
    }

    @Override
    public void onClick(View v) {
        if(v.getId() == R.id.back_MainPage)
        {
            Intent i = new Intent(getApplicationContext(), Main_Page.class) ;
            startActivity(i) ;
            finish() ;
        }
    }
}