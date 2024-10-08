package com.example.loginscreen;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.List;


public class FoodListAdapter extends ArrayAdapter<FoodItemObject>{

    public FoodListAdapter(Context context, List<FoodItemObject> items){
        super(context, 0, items);
    }

    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        // need to get data for the position
        FoodItemObject item = getItem(position);

        // Check to see if an existing view is already being used
        if (convertView == null) {
            // need Layout xml
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.food_list_layout, parent, false);
        }

        // Lookup view for data population
        // Sets the views based on the the list view by id in the XML file.
        /**
         * TextView itemName = convertView.findViewById(R.id.itemName);
         * TextView itemEmail = convertView.findViewById(R.id.itemEmail);
         * TextView id = convertView.findViewById(R.id.num);
         */

        assert item != null;
        /**
         * itemName.setText(item.getName());
         * itemEmail.setText(item.getEmail());
         * id.setText(item.getId());
         */

        // returns completed view;
        return convertView;
    }




}
