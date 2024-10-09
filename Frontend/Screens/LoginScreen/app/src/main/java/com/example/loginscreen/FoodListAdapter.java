package com.example.loginscreen;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.List;


public class FoodListAdapter extends ArrayAdapter<FoodItemObject>{

    public FoodListAdapter(Context context, List<FoodItemObject> items){
        super(context, 0, items);
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        // need to get data for the position
        FoodItemObject item = getItem(position);

        // Check to see if an existing view is already being used
        if (convertView == null) {
            // need Layout xml
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.food_list_layout, parent, false);
        }


        // Values that will change per food
        TextView name = convertView.findViewById(R.id.foodName);
        TextView servings = convertView.findViewById(R.id.servingsValue);
        TextView calories = convertView.findViewById(R.id.foodCalsValue);
        TextView protein = convertView.findViewById(R.id.foodProteinValue);
        TextView carbs = convertView.findViewById(R.id.foodCarbsValue);
        TextView fat = convertView.findViewById(R.id.foodFatValue);

        TextView caloriesView = convertView.findViewById(R.id.foodCals);
        TextView proteinView = convertView.findViewById(R.id.foodProtein);
        TextView carbsView = convertView.findViewById(R.id.foodCarbs);
        TextView fatView = convertView.findViewById(R.id.foodFat);
        // buttons for each listing
        Button deleteFood = convertView.findViewById(R.id.deleteButton);
        Button modifyServings = convertView.findViewById(R.id.modifyButton);


        assert item != null;


        // set text values to the values of the item (which is the food)
        name.setText(item.getName());
        servings.setText(item.getServings());
        calories.setText(item.getCals());
        protein.setText(item.getProtein());
        carbs.setText(item.getCarbs());
        fat.setText(item.getFat());


        // returns completed view;
        return convertView;
    }




}
