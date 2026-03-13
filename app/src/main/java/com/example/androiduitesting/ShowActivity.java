package com.example.androiduitesting;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class ShowActivity extends AppCompatActivity {

    public static final String EXTRA_CITY_NAME = "com.example.androiduitesting.CITY_NAME";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show);

        // Retrieve the city name passed via Intent
        Intent intent = getIntent();
        String cityName = intent.getStringExtra(EXTRA_CITY_NAME);

        // Display the city name
        TextView cityNameTextView = findViewById(R.id.textView_cityName);
        cityNameTextView.setText(cityName);

        // Back button returns to MainActivity
        Button backButton = findViewById(R.id.button_back);
        backButton.setOnClickListener(v -> finish());
    }
}