package com.example.intents;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {

    Intent intent;

    TextView tvName, tvPhone, tvAge, tvFruits;
    Button btnBack;

    String name,phone;
    float age;
    String [] fruits;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvName = findViewById(R.id.tvName);
        tvAge = findViewById(R.id.tvAge);
        tvPhone = findViewById(R.id.tvPhone);
        tvFruits = findViewById(R.id.tvFruit);
        btnBack = findViewById(R.id.btnBack);

        intent = getIntent();

        name = intent.getStringExtra("name");
        phone = intent.getStringExtra("phone");
        age = intent.getFloatExtra("age",0);
        fruits = intent.getStringArrayExtra("fruits");

        tvName.setText(name);
        tvAge.setText(String.valueOf(age));
        tvPhone.setText(phone);


        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });


    }
}