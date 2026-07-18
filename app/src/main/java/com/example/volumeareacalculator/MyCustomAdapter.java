package com.example.volumeareacalculator;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class MyCustomAdapter extends ArrayAdapter<Shape> {
    public ArrayList<Shape> shapesArrayList;
    Context context;

    public MyCustomAdapter(ArrayList<Shape> shapesArrayList, Context context) {
        super(context, R.layout.custom_item, shapesArrayList);
        this.shapesArrayList = shapesArrayList;
        this.context = context;
    }
    public static class ViewHolder{
        TextView shapeName;
        ImageView shapeImg;
    }

    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        //get shape object for current position
        Shape shapes = getItem(position);
        //Inflating layout
        ViewHolder myViewHolder;
        if(convertView == null){//no view went off the screen so create a new view
            myViewHolder = new ViewHolder();
            LayoutInflater inflater = LayoutInflater.from(getContext());
            convertView = inflater.inflate(R.layout.custom_item, parent, false);

            //finding views
            myViewHolder.shapeName = (TextView) convertView.findViewById(R.id.textView);
            myViewHolder.shapeImg = (ImageView) convertView.findViewById(R.id.imageView);

            //setting tag to retrieve in else block
            convertView.setTag(myViewHolder);

        }else{
            myViewHolder = (ViewHolder) convertView.getTag();
        }
        //getting data from the model class (Shape)
        myViewHolder.shapeName.setText(shapes.getShapeName());
        myViewHolder.shapeImg.setImageResource(shapes.getShapeImage());
        return convertView;
    }
}
