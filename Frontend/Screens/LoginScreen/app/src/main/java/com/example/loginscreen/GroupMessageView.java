package com.example.loginscreen;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.ScrollView;
import android.view.View;

public class GroupMessageView extends AppCompatActivity {

    private Button sendButton, backButton;
    private EditText messageEditText;
    private TextView conversationTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.group_message_view);

        sendButton = findViewById(R.id.sendButton);
        backButton = findViewById(R.id.backButton);
        messageEditText = findViewById(R.id.messageEditText);
        conversationTextView = findViewById(R.id.tx1);


        sendButton.setOnClickListener(v -> {
            String message = messageEditText.getText().toString();
            if (!message.isEmpty()) {
                conversationTextView.append("\n" + message);
                messageEditText.setText("");  // Clear input after sending
            }
        });

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(GroupMessageView.this, SingleGroupDashboard.class);
                startActivity(intent);
            }
        });
    }

}
