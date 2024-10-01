package com.example.androidexample;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.List;

public class ListAdapter extends ArrayAdapter<ListItemObjectNew> {

    public ListAdapter(Context context, List<ListItemObjectNew> items) {
        super(context, 0, items);
    }

    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        // Get the data item for this position
        ListItemObjectNew item = getItem(position);

        // Check if an existing view is being reused, otherwise inflate the view
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item, parent, false);
        }

        // Lookup view for data population
        // Sets the views based on the the list view by id in the XML file.
        TextView itemName = convertView.findViewById(R.id.itemName);
        TextView itemEmail = convertView.findViewById(R.id.itemEmail);
        TextView id = convertView.findViewById(R.id.num);

        // Populate the data into the template view using the data object
        assert item != null;
        // Sets the fields
        itemName.setText(item.getName());
        itemEmail.setText(item.getEmail());
        id.setText(item.getId());

        // Return the completed view to render on screen
        return convertView;
    }
}

