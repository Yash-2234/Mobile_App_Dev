package com.yash.myapplication;

import android.media.AudioManager;
import android.media.ToneGenerator;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class MainActivity extends AppCompatActivity {

    private TextView clockText;
    private EditText alarmInput;
    private TextView statusText;
    private LocalTime alarmTime = null;
    private boolean isAlarmActive = false;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
    private final DateTimeFormatter alarmFormatter = DateTimeFormatter.ofPattern("HH:mm");
    private ToneGenerator toneGenerator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        clockText = findViewById(R.id.clockText);
        alarmInput = findViewById(R.id.alarmInput);
        statusText = findViewById(R.id.statusText);
        Button setAlarmButton = findViewById(R.id.setAlarmButton);
        Button stopAlarmButton = findViewById(R.id.stopAlarmButton);
        Button resetButton = findViewById(R.id.resetButton);

        toneGenerator = new ToneGenerator(AudioManager.STREAM_ALARM, 100);

        setAlarmButton.setOnClickListener(v -> {
            String input = alarmInput.getText().toString();
            try {
                alarmTime = LocalTime.parse(input, alarmFormatter);
                isAlarmActive = true;
                statusText.setText("Alarm set for " + alarmTime.toString());
                Toast.makeText(this, "Alarm Set!", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                statusText.setText("Invalid time format!");
                alarmTime = null;
                isAlarmActive = false;
            }
        });

        stopAlarmButton.setOnClickListener(v -> {
            isAlarmActive = false;
            statusText.setText("Alarm stopped");
            Toast.makeText(this, "Alarm Stopped", Toast.LENGTH_SHORT).show();
        });

        resetButton.setOnClickListener(v -> {
            alarmTime = null;
            isAlarmActive = false;
            alarmInput.setText("");
            statusText.setText("No alarm set");
            Toast.makeText(this, "Reset complete", Toast.LENGTH_SHORT).show();
        });

        startClock();
    }

    private void startClock() {
        handler.post(new Runnable() {
            @Override
            public void run() {
                LocalTime now = LocalTime.now();
                clockText.setText(now.format(timeFormatter));

                if (isAlarmActive && alarmTime != null && 
                    now.getHour() == alarmTime.getHour() && 
                    now.getMinute() == alarmTime.getMinute()) {
                    
                    statusText.setText("ALARM RINGING!");
                    // Beep sound
                    toneGenerator.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 200);
                    
                    if (now.getSecond() % 5 == 0) {
                        Toast.makeText(MainActivity.this, "*** BEEP BEEP BEEP! ***", Toast.LENGTH_SHORT).show();
                    }
                }

                handler.postDelayed(this, 1000);
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (toneGenerator != null) {
            toneGenerator.release();
        }
    }
}
