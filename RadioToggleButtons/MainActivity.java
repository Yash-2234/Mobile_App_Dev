package com.yash.practicle6;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etName;
    private RadioGroup radioGroupGender;
    private CheckBox cbTerms;
    private ToggleButton toggleNotifications;
    private Button btnSubmit;
    private ImageButton ibDemo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        etName = findViewById(R.id.etName);
        radioGroupGender = findViewById(R.id.radioGroupGender);
        cbTerms = findViewById(R.id.cbTerms);
        toggleNotifications = findViewById(R.id.toggleNotifications);
        btnSubmit = findViewById(R.id.btnSubmit);
        ibDemo = findViewById(R.id.ibDemo);

        // Button Click Listener
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                submitForm();
            }
        });

        // ImageButton Click Listener
        ibDemo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Image Button Clicked!", Toast.LENGTH_SHORT).show();
            }
        });

        // ToggleButton Listener
        toggleNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String status = isChecked ? "Enabled" : "Disabled";
            Toast.makeText(MainActivity.this, "Notifications " + status, Toast.LENGTH_SHORT).show();
        });

        // CheckBox Listener (optional, usually checked on submit)
        cbTerms.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                Toast.makeText(MainActivity.this, "Terms Accepted", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void submitForm() {
        String name = etName.getText().toString();
        
        // Get RadioButton value
        int selectedId = radioGroupGender.getCheckedRadioButtonId();
        String gender = "";
        if (selectedId != -1) {
            RadioButton rbSelected = findViewById(selectedId);
            gender = rbSelected.getText().toString();
        }

        boolean isTermsAccepted = cbTerms.isChecked();
        boolean isNotificationsOn = toggleNotifications.isChecked();

        if (name.isEmpty()) {
            Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
            return;
        }

        if (gender.isEmpty()) {
            Toast.makeText(this, "Please select gender", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!isTermsAccepted) {
            Toast.makeText(this, "Please accept terms", Toast.LENGTH_SHORT).show();
            return;
        }

        String message = "Name: " + name + 
                        "\nGender: " + gender + 
                        "\nNotifications: " + (isNotificationsOn ? "On" : "Off");
        
        Toast.makeText(this, "Registration Successful!\n" + message, Toast.LENGTH_LONG).show();
    }
}
