package com.example.database;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class MainActivityJava extends AppCompatActivity {

    private EditText etName, etPhone;
    private Button btnAdd, btnView;
    private TextView tvContacts;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_java);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        btnAdd = findViewById(R.id.btnAdd);
        btnView = findViewById(R.id.btnView);
        tvContacts = findViewById(R.id.tvContacts);

        dbHelper = new DatabaseHelper(this);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etName.getText().toString();
                String phone = etPhone.getText().toString();

                if (!name.isEmpty() && !phone.isEmpty()) {
                    dbHelper.addContact(name, phone);
                    etName.setText("");
                    etPhone.setText("");
                    Toast.makeText(MainActivityJava.this, "Contact Added", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivityJava.this, "Please enter all details", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                List<String> contacts = dbHelper.getAllContacts();
                StringBuilder builder = new StringBuilder();
                for (String contact : contacts) {
                    builder.append(contact).append("\n\n");
                }
                tvContacts.setText(builder.toString());
            }
        });
    }
}
