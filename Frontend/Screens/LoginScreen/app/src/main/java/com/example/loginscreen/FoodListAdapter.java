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




}
