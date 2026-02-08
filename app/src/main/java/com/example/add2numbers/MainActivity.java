package com.example.add2numbers;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }
    public void add(View view){
        EditText a=findViewById(R.id.num1);
        int num_1= Integer.parseInt(a.getText().toString());
        EditText b=findViewById(R.id.num2);
        int num_2= Integer.parseInt(b.getText().toString());
        int k=num_1 + num_2;
        TextView c=findViewById(R.id.textView2);
        c.setText("The answer is: " +k);


    }
    public void gender(View view ){
//        TextView c=findViewById(R.id.textView2);
//        if( ((RadioButton)findViewById(R.id.radioMale)).isChecked()){
//
//            c.setText("a");
//        }
//        if( ((RadioButton)findViewById(R.id.radioFemale)).isChecked()){
//
//            c.setText("b");
//        }
        TextView c = findViewById(R.id.textView2);
        RadioButton male = findViewById(R.id.radioMale);
        RadioButton female = findViewById(R.id.radioFemale);

        if (male.isChecked()) {
            c.setText("you are a male");
        } else if (female.isChecked()) {
            c.setText("you are a female");
        } else {
            c.setText("Please select gender");
        }


    }
    public void next(View v){
        Intent intent=new Intent(this,MainActivity2.class);
        startActivity(intent);
    }
}