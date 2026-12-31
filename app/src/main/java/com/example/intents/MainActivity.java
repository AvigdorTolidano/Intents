package com.example.intents;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    /*
    *
    * Creating the variables we need to use on this activity
    * create the object we use and make change with
    *
    * */
    Context context = this;
    String name , phone;
    float age;

    String [] fruits;

    EditText etName, etPhone, etAge, etFruit1, etFruit2, etFruit3;

    Button btnGo;

    Intent intent;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        /*
        *
        * Set the contents from xml to the java objects
        *
        * */
        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etAge = findViewById(R.id.etAge);
        etFruit1 = findViewById(R.id.etFruit1);
        etFruit2 = findViewById(R.id.etFruit2);
        etFruit3 = findViewById(R.id.etFruit3);
        btnGo = findViewById(R.id.btnGo);

        btnGo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                name = etName.getText().toString();
                phone = etPhone.getText().toString();
                age = Float.parseFloat(etAge.getText().toString());
                fruits = new String[3];
                fruits[0] = etFruit1.getText().toString();
                fruits[1] = etFruit2.getText().toString();
                fruits[2] = etFruit3.getText().toString();

                                   //from    // to
                intent = new Intent(context, SecondActivity.class);

                /*
                * add the data we want to use on ActivitySecond
                * */
                intent.putExtra("name" , name);
                intent.putExtra("phone" , phone);
                intent.putExtra("age" , age);
                intent.putExtra("fruits", fruits);

                /*
                * move to ActivitySecond
                * */
                startActivity(intent);

            }
        });



    }
}