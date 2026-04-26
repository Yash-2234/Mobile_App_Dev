package com.example.popup;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.popup.R;

public class MainActivity extends AppCompatActivity {

    Button btnMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnMenu = findViewById(R.id.btnMenu);

        btnMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Create Popup Menu
                PopupMenu popupMenu = new PopupMenu(MainActivity.this, btnMenu);

                // Inflate menu
                popupMenu.getMenuInflater().inflate(R.menu.popup_menu, popupMenu.getMenu());

                // Handle clicks
                popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {

                        if (item.getItemId() == R.id.view) {
                            Toast.makeText(MainActivity.this, "View clicked", Toast.LENGTH_SHORT).show();
                            return true;

                        } else if (item.getItemId() == R.id.edit) {
                            Toast.makeText(MainActivity.this, "Edit clicked", Toast.LENGTH_SHORT).show();
                            return true;

                        } else if (item.getItemId() == R.id.delete) {
                            Toast.makeText(MainActivity.this, "Delete clicked", Toast.LENGTH_SHORT).show();
                            return true;
                        }

                        return false;
                    }
                });

                // Show menu
                popupMenu.show();
            }
        });
    }
}