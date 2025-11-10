package com.example.comp1786_logbook1_calculator;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    EditText etNum1, etNum2;
    Button btnAdd, btnSubtract, btnMultiply, btnDivide;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNum1 = findViewById(R.id.editTextNumber1);
        etNum2 = findViewById(R.id.editTextNumber2);
        btnAdd = findViewById(R.id.buttonAdd);
        btnSubtract = findViewById(R.id.buttonSubtract);
        btnMultiply = findViewById(R.id.buttonMultiply);
        btnDivide = findViewById(R.id.buttonDivide);
        tvResult = findViewById(R.id.textViewResult);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate('+');
            }
        });

        btnSubtract.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate('-');
            }
        });

        btnMultiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate('*');
            }
        });

        btnDivide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate('/');
            }
        });
    }

    @SuppressLint("SetTextI18n")
    private void calculate(char operator) {
        String strNum1 = etNum1.getText().toString();
        String strNum2 = etNum2.getText().toString();

        if (TextUtils.isEmpty(strNum1)) {
            etNum1.setError(getString(R.string.error_empty_input));
            return;
        }
        if (TextUtils.isEmpty(strNum2)) {
            etNum2.setError(getString(R.string.error_empty_input));
            return;
        }

        try {
            double num1 = Double.parseDouble(strNum1);
            double num2 = Double.parseDouble(strNum2);
            double result = 0;

            switch (operator) {
                case '+':
                    result = num1 + num2;
                    break;
                case '-':
                    result = num1 - num2;
                    break;
                case '*':
                    result = num1 * num2;
                    break;
                case '/':
                    if (num2 == 0) {
                        etNum2.setError(getString(R.string.error_divide_by_zero));
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

            tvResult.setText(getString(R.string.result_prefix) + " " + result);

        } catch (NumberFormatException e) {
            tvResult.setText("Error: Invalid Number Format");
        }
    }
}