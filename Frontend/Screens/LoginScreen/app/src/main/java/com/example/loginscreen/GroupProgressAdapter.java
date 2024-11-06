package com.example.loginscreen;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import java.util.List;

public class GroupProgressAdapter extends ArrayAdapter<GroupProgressObject> {

    private Context context;
    private List<GroupProgressObject> users;
    private static final String CHANNEL_ID = "nudge_channel";

    public GroupProgressAdapter(Context context, List<GroupProgressObject> users) {
        super(context, 0, users);
        this.context = context;
        this.users = users;
        createNotificationChannel();
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        GroupProgressObject user = getItem(position);

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.group_progress_listlayout, parent, false);
        }

        TextView personName = convertView.findViewById(R.id.personName);
        TextView personCalories = convertView.findViewById(R.id.personCalories);
        TextView personProtein = convertView.findViewById(R.id.personProtein);
        TextView personCarbs = convertView.findViewById(R.id.personCarbs);
        TextView personFat = convertView.findViewById(R.id.personFat);
        Button viewProfileButton = convertView.findViewById(R.id.viewProfileButton);
        Button nudgeButton = convertView.findViewById(R.id.nudgeButton);

        if (user != null) {
            personName.setText(user.getUsername());
            personCalories.setText("Calories: " + user.getTotalCalories());
            personProtein.setText("Protein: " + user.getTotalProtein() + "g");
            personCarbs.setText("Carbs: " + user.getTotalCarbs() + "g");
            personFat.setText("Fat: " + user.getTotalFat() + "g");

            viewProfileButton.setOnClickListener(v -> {
                Intent intent = new Intent(context, UserInfo.class);
                context.startActivity(intent);
            });

            nudgeButton.setOnClickListener(v -> {
                sendNudgeNotification(user.getUsername());
                sendNudgeNotificationToSelf();
            });
        }

        return convertView;
    }

    private void sendNudgeNotification(String username) {
        if (ActivityCompat.checkSelfPermission(context, android.Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED) {
            NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                    .setContentTitle("Nudge Sent")
                    .setContentText("You nudged " + username)
                    .setPriority(NotificationCompat.PRIORITY_HIGH)
                    .setAutoCancel(true)
                    .setSmallIcon(android.R.drawable.ic_dialog_info);

            NotificationManagerCompat notificationManager = NotificationManagerCompat.from(context);
            notificationManager.notify((int) System.currentTimeMillis(), builder.build());
        }
    }

    private void sendNudgeNotificationToSelf() {
        if (ActivityCompat.checkSelfPermission(context, android.Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED) {
            NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                    .setContentTitle("Nudge Sent")
                    .setContentText("You sent a nudge!")
                    .setPriority(NotificationCompat.PRIORITY_HIGH)
                    .setAutoCancel(true)
                    .setSmallIcon(android.R.drawable.ic_dialog_info);

            NotificationManagerCompat notificationManager = NotificationManagerCompat.from(context);
            notificationManager.notify((int) System.currentTimeMillis(), builder.build());
        }
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "Nudge Notifications";
            String description = "Notifications for user nudges";
            int importance = NotificationManager.IMPORTANCE_HIGH;
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, name, importance);
            channel.setDescription(description);
            NotificationManager notificationManager = context.getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(channel);
        }
    }
}
