package com.example.final_project;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class magical_switching_page extends AppCompatActivity implements SensorEventListener, View.OnClickListener {

    SensorManager sm ;
    Sensor as ;

    TextView output ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_magical_switching_page);
        sm = (SensorManager) getSystemService(SENSOR_SERVICE) ;
        as = sm.getDefaultSensor(Sensor.TYPE_ACCELEROMETER) ;
    }

    @Override
    protected void onResume()
    {
        super.onResume() ;
        sm.registerListener(this, as, SensorManager.SENSOR_DELAY_NORMAL) ;
    }

    @Override
    protected void onPause()
    {
        super.onPause() ;
        sm.unregisterListener(this) ;
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        Sensor mySensor = event.sensor ;
        if(mySensor.getType() == Sensor.TYPE_ACCELEROMETER)
        {
            float x = event.values[0] ;
            float y = event.values[1] ;
            float z = event.values[2] ;
            if(x > 6)
            {
                Intent left_shift = new Intent(getApplicationContext(), left.class) ;
                startActivity(left_shift) ;
            }
            else if(x < -6)
            {
                Intent right_shift = new Intent(getApplicationContext(), right.class) ;
                startActivity(right_shift) ;
            }
            else if(y < 3)
            {
                Intent font_shift = new Intent(getApplicationContext(), font.class) ;
                startActivity(font_shift) ;
            }
            else if(z < -8)
            {
                Intent back_shift = new Intent(getApplicationContext(), back.class) ;
                startActivity(back_shift) ;
            }
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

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