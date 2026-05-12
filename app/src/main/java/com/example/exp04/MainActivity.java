package com.example.exp04;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText nameInput;
    Spinner subjectSpinner;
    RadioGroup genderGroup;
    CheckBox grad, pg, phd;
    Button submitBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameInput = findViewById(R.id.nameInput);
        subjectSpinner = findViewById(R.id.subjectSpinner);
        genderGroup = findViewById(R.id.genderRadioGroup);
        grad = findViewById(R.id.graduateCheck);
        pg = findViewById(R.id.postGraduateCheck);
        phd = findViewById(R.id.phdCheck);
        submitBtn = findViewById(R.id.submitButton);

        // Spinner Data
        String[] subjects = {"CS", "IT", "ENTC", "Mechanical"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, subjects);
        subjectSpinner.setAdapter(adapter);

        submitBtn.setOnClickListener(v -> {
            saveData();
            startActivity(new Intent(MainActivity.this, ShowActivity.class));
        });
    }

    private void saveData() {
        SharedPreferences sp = getSharedPreferences("Data", MODE_PRIVATE);
        SharedPreferences.Editor ed = sp.edit();

        ed.putString("name", nameInput.getText().toString());
        ed.putString("subject", subjectSpinner.getSelectedItem().toString());

        String gender = (genderGroup.getCheckedRadioButtonId() == R.id.maleRadio)
                ? "Male" : "Female";
        ed.putString("gender", gender);

        ArrayList<String> list = new ArrayList<>();
        if (grad.isChecked()) list.add("Graduate");
        if (pg.isChecked()) list.add("Post Graduate");
        if (phd.isChecked()) list.add("PhD");

        ed.putString("qualification", String.join(", ", list));

        ed.apply();
    }
}