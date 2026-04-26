package com.example.sdcard;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import android.view.View;

import java.io.File;
import java.io.FileOutputStream;
import java.util.Date;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnWrite = findViewById(R.id.btn_write);
        btnWrite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                writeDataToExternalStorage();
            }
        });
    }

    private void writeDataToExternalStorage() {
        String fileName = "sdcard_test.txt";
        String content = "This is a test file written to external storage at " + new Date().toString();

        File folder = getExternalFilesDir(null);

        if (folder != null) {
            File file = new File(folder, fileName);
            try (FileOutputStream stream = new FileOutputStream(file)) {
                stream.write(content.getBytes());
                Toast.makeText(this, "Successfully saved to:\n" + file.getAbsolutePath(), Toast.LENGTH_LONG).show();
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(this, "Error saving file: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "External storage not available", Toast.LENGTH_SHORT).show();
        }
    }
}
