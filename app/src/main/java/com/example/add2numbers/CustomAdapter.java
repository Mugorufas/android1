package com.example.add2numbers;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class CustomAdapter extends ArrayAdapter<String> {
    Context context;
    String[] names;
    int[] images;
    public CustomAdapter(Context context, String[] names, int[] images) {
        super(context, R.layout.activity_image_list_view, names);
        this.context = context;
        this.names = names;
        this.images = images;
    }
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View row = inflater.inflate(R.layout.activity_image_list_view, parent, false);

        ImageView imageView = row.findViewById(R.id.imageView);
        TextView textView = row.findViewById(R.id.textView);

        imageView.setImageResource(images[position]);
        textView.setText(names[position]);

        return row;
    }

}
