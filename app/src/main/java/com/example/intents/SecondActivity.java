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

    String [] fruits ;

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

        fruits = intent.getStringArrayExtra("fruits");

        tvName.setText(intent.getStringExtra("name"));
        tvAge.setText(String.valueOf(intent.getFloatExtra("age",0)));
        tvPhone.setText(intent.getStringExtra("phone"));
        tvFruits.setText(fruits[0] + ", " + fruits[1] + ", " + fruits[2]);


        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });


    }
}