package com.example.add2numbers;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ListView;

public class MainActivity6 extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main6);
        String[] names = {"Rufas", "Mary", "John", "Alex"};
        int[] images = {R.drawable.user, R.drawable.user, R.drawable.user, R.drawable.user};
        ListView listview=findViewById(R.id.listview1);

        CustomAdapter adapter = new CustomAdapter(this, names, images);
        listview.setAdapter(adapter);
    }

}