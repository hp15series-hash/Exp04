package com.example.exp04;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ShowActivity extends AppCompatActivity {

    TextView name, subject, gender, qualification;
    Button backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show);

        // Initialize Views
        name = findViewById(R.id.nameText);
        subject = findViewById(R.id.subjectText);
        gender = findViewById(R.id.genderText);
        qualification = findViewById(R.id.qualificationsText);
        backButton = findViewById(R.id.backButton);

        // Load Data
        SharedPreferences sp = getSharedPreferences("Data", MODE_PRIVATE);

        name.setText(sp.getString("name", ""));
        subject.setText(sp.getString("subject", ""));
        gender.setText(sp.getString("gender", ""));
        qualification.setText(sp.getString("qualification", ""));

        // Back Button Action
        backButton.setOnClickListener(v -> finish());
    }
}