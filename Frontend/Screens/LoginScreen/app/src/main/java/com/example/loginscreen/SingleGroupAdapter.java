package com.example.loginscreen;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;

import java.util.List;

public class SingleGroupAdapter extends ArrayAdapter<SingleGroupObject> {

    private Context context;
    private List<SingleGroupObject> items;

    public SingleGroupAdapter(Context context, List<SingleGroupObject> items) {
        super(context, 0, items);
        this.context = context;
        this.items = items;
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        SingleGroupObject item = getItem(position);

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.single_group_listlayout, parent, false);
        }

        // Initialize Views
        TextView personName = convertView.findViewById(R.id.personName);
        TextView personCalories = convertView.findViewById(R.id.personCalories);
        TextView personProtein = convertView.findViewById(R.id.personProtein);
        TextView personCarbs = convertView.findViewById(R.id.personCarbs);
        TextView personFat = convertView.findViewById(R.id.personFat);
        Button viewProfileButton = convertView.findViewById(R.id.viewProfileButton);

        // Ensure item is not null before accessing its properties
        if (item != null) {
            // Sets the username of the person.
            personName.setText(item.getUsername());

            // Set the nutritional information of the person.
//            personCalories.setText("Calories: " + item.getTotalCalories());
//            personProtein.setText("Protein: " + item.getTotalProtein() + "g");
//            personCarbs.setText("Carbs: " + item.getTotalCarbs() + "g");
//            personFat.setText("Fat: " + item.getTotalFat() + "g");

            viewProfileButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(context, "Viewing profile for " + item.getUsername(), Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(context, UserInfo.class);
                    context.startActivity(intent);
                }
            });
        }

        return convertView;
    }
}

