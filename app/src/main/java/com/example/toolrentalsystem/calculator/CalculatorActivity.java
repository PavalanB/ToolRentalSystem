package com.example.toolrentalsystem.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.toolrentalsystem.R;

public class CalculatorActivity extends AppCompatActivity implements View.OnClickListener {

    private TextView textViewResult;
    private String expression = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        textViewResult = findViewById(R.id.textViewResult);

        findViewById(R.id.button0).setOnClickListener(this);
        findViewById(R.id.button1).setOnClickListener(this);
        findViewById(R.id.button2).setOnClickListener(this);
        findViewById(R.id.button3).setOnClickListener(this);
        findViewById(R.id.button4).setOnClickListener(this);
        findViewById(R.id.button5).setOnClickListener(this);
        findViewById(R.id.button6).setOnClickListener(this);
        findViewById(R.id.button7).setOnClickListener(this);
        findViewById(R.id.button8).setOnClickListener(this);
        findViewById(R.id.button9).setOnClickListener(this);
        findViewById(R.id.buttonAdd).setOnClickListener(this);
        findViewById(R.id.buttonSubtract).setOnClickListener(this);
        findViewById(R.id.buttonMultiply).setOnClickListener(this);
        findViewById(R.id.buttonDivide).setOnClickListener(this);
        findViewById(R.id.buttonDot).setOnClickListener(this);
        findViewById(R.id.buttonEquals).setOnClickListener(this);
        findViewById(R.id.buttonClear).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        String buttonText = ((Button) v).getText().toString();
        int id = v.getId();
        if (id == R.id.buttonClear) {
            expression = "";
            textViewResult.setText("0");
        } else if (id == R.id.buttonEquals) {
            calculateResult();
        } else {
            if (expression.equals("0")) {
                expression = buttonText;
            } else {
                expression += buttonText;
            }
            textViewResult.setText(expression);
        }
    }

    private void calculateResult() {
        try {
            // This is a simple evaluation, for a real app, use a library like exp4j
            String[] tokens = expression.split("(?<=[-+*/])|(?=[-+*/])");
            double result = Double.parseDouble(tokens[0]);

            for (int i = 1; i < tokens.length; i += 2) {
                String operator = tokens[i];
                double nextOperand = Double.parseDouble(tokens[i + 1]);

                switch (operator) {
                    case "+":
                        result += nextOperand;
                        break;
                    case "-":
                        result -= nextOperand;
                        break;
                    case "*":
                        result *= nextOperand;
                        break;
                    case "/":
                        if (nextOperand == 0) {
                            textViewResult.setText("Error");
                            return;
                        }
                        result /= nextOperand;
                        break;
                }
            }
            textViewResult.setText(String.valueOf(result));
            expression = String.valueOf(result);
        } catch (Exception e) {
            textViewResult.setText("Error");
            expression = "";
        }
    }
}
