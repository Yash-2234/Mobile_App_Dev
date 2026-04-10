package com.yash.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

public class CalculatorActivity extends AppCompatActivity {

    private TextView textViewDisplay;
    private StringBuilder input = new StringBuilder();
    private String operator = "";
    private Double firstValue = null;
    private DecimalFormat df = new DecimalFormat("#.##########");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        textViewDisplay = findViewById(R.id.textViewDisplay);

        int[] buttonIds = {
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };

        View.OnClickListener numberClickListener = v -> {
            Button b = (Button) v;
            input.append(b.getText().toString());
            updateDisplay();
        };

        for (int id : buttonIds) {
            findViewById(id).setOnClickListener(numberClickListener);
        }

        findViewById(R.id.btnDot).setOnClickListener(v -> {
            if (input.indexOf(".") == -1) {
                if (input.length() == 0) {
                    input.append("0");
                }
                input.append(".");
                updateDisplay();
            }
        });

        findViewById(R.id.btnPlus).setOnClickListener(v -> setOperator("+"));
        findViewById(R.id.btnMinus).setOnClickListener(v -> setOperator("-"));
        findViewById(R.id.btnMultiply).setOnClickListener(v -> setOperator("*"));
        findViewById(R.id.btnDivide).setOnClickListener(v -> setOperator("/"));

        findViewById(R.id.btnEqual).setOnClickListener(v -> calculate());
        findViewById(R.id.btnClear).setOnClickListener(v -> clear());
    }

    private void updateDisplay() {
        StringBuilder fullText = new StringBuilder();
        if (firstValue != null) {
            fullText.append(df.format(firstValue));
            if (!operator.isEmpty()) {
                fullText.append(" ").append(operator).append(" ");
            }
        }
        fullText.append(input.toString());
        
        String result = fullText.toString();
        textViewDisplay.setText(result.isEmpty() ? "0" : result);
    }

    private void setOperator(String op) {
        if (input.length() > 0) {
            if (firstValue == null) {
                firstValue = Double.parseDouble(input.toString());
            } else if (!operator.isEmpty()) {
                // Allows chaining operations like 1 + 2 + 3
                calculateIntermediate();
            }
            operator = op;
            input.setLength(0);
            updateDisplay();
        } else if (firstValue != null) {
            operator = op;
            updateDisplay();
        }
    }

    private void calculateIntermediate() {
        if (firstValue != null && !operator.isEmpty() && input.length() > 0) {
            double secondValue = Double.parseDouble(input.toString());
            performCalculation(secondValue);
        }
    }

    private void calculate() {
        if (firstValue != null && !operator.isEmpty() && input.length() > 0) {
            double secondValue = Double.parseDouble(input.toString());
            performCalculation(secondValue);
            operator = "";
            input.setLength(0);
            updateDisplay();
            // Reset after showing result so next input starts fresh or uses result as firstValue
            // Actually, for a simple calculator, we can keep the result in firstValue
        }
    }

    private void performCalculation(double secondValue) {
        switch (operator) {
            case "+": firstValue += secondValue; break;
            case "-": firstValue -= secondValue; break;
            case "*": firstValue *= secondValue; break;
            case "/": 
                if (secondValue != 0) {
                    firstValue /= secondValue;
                } else {
                    textViewDisplay.setText("Error");
                    clearState();
                    return;
                }
                break;
        }
    }

    private void clear() {
        clearState();
        textViewDisplay.setText("0");
    }

    private void clearState() {
        input.setLength(0);
        firstValue = null;
        operator = "";
    }
}
