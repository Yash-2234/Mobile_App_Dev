package com.yash.smstel;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText phoneNumberEditText;
    private EditText messageEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        phoneNumberEditText = findViewById(R.id.phoneNumberEditText);
        messageEditText = findViewById(R.id.messageEditText);

        Button dialButton = findViewById(R.id.dialButton);
        Button smsButton = findViewById(R.id.smsButton);

        dialButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String phoneNumber = phoneNumberEditText.getText().toString().trim();
                String formattedNumber = formatTo10Digits(phoneNumber);
                
                if (formattedNumber != null) {
                    dialPhoneNumber(formattedNumber);
                } else {
                    phoneNumberEditText.setError("Enter a valid 10-digit number");
                    Toast.makeText(MainActivity.this, "Please enter a valid 10-digit Indian mobile number", Toast.LENGTH_SHORT).show();
                }
            }
        });

        smsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String phoneNumber = phoneNumberEditText.getText().toString().trim();
                String message = messageEditText.getText().toString().trim();
                String formattedNumber = formatTo10Digits(phoneNumber);

                if (formattedNumber == null) {
                    phoneNumberEditText.setError("Enter a valid 10-digit number");
                    Toast.makeText(MainActivity.this, "Please enter a valid 10-digit Indian mobile number", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (message.isEmpty()) {
                    messageEditText.setError("Message cannot be empty");
                    return;
                }

                sendSMS(formattedNumber, message);
            }
        });
    }

    private String formatTo10Digits(String number) {
        // Remove all non-numeric characters
        String cleanNumber = number.replaceAll("[^0-9]", "");
        
        // If it starts with 91 and has 12 digits, take last 10
        if (cleanNumber.length() == 12 && cleanNumber.startsWith("91")) {
            return cleanNumber.substring(2);
        }
        
        // If it starts with 0 and has 11 digits, take last 10
        if (cleanNumber.length() == 11 && cleanNumber.startsWith("0")) {
            return cleanNumber.substring(1);
        }
        
        // If it is exactly 10 digits, return it
        if (cleanNumber.length() == 10) {
            return cleanNumber;
        }
        
        return null; // Invalid format
    }

    private void dialPhoneNumber(String phoneNumber) {
        // Prepending +91 to ensure it shows as an Indian mobile number in the dialer
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:+91" + phoneNumber));
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        }
    }

    private void sendSMS(String phoneNumber, String message) {
        // Prepending +91 for the recipient number
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("smsto:+91" + phoneNumber));
        intent.putExtra("sms_body", message);
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        }
    }
}
