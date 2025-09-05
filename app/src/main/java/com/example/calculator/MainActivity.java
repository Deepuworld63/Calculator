package com.example.calculator;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    TextView head, result;
    EditText n1, n2;
    Button add, subtract, multi, div, mod, pow;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // ✅ load the XML first
        setContentView(R.layout.activity_main);

        // ✅ then connect the views
        head = findViewById(R.id.head);
        result = findViewById(R.id.result);
        n1 = findViewById(R.id.n1);
        n2 = findViewById(R.id.n2);
        add = findViewById(R.id.add);
        subtract = findViewById(R.id.subtract);
        multi = findViewById(R.id.multi);
        div = findViewById(R.id.div);
        mod = findViewById(R.id.mod);
        pow = findViewById(R.id.pow);

        // ➕ ADDITION
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate('+');
            }
        });

        // ➖ SUBTRACTION
        subtract.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate('-');
            }
        });

        // ✖ MULTIPLICATION
        multi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate('*');
            }
        });

        // ➗ DIVISION
        div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate('/');
            }
        });

        // % MODULUS
        mod.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate('%');
            }
        });

        // ^ POWER
        pow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate('^');
            }
        });
    }

    // 🔹 Helper function to reduce code repetition
    private void calculate(char op) {
        String s1 = n1.getText().toString();
        String s2 = n2.getText().toString();

        if (!s1.isEmpty() && !s2.isEmpty()) {
            int num1 = Integer.parseInt(s1);
            int num2 = Integer.parseInt(s2);
            double res = 0;

            switch (op) {
                case '+': res = num1 + num2; break;
                case '-': res = num1 - num2; break;
                case '*': res = num1 * num2; break;
                case '/':
                    if (num2 != 0) res = (double) num1 / num2;
                    else { result.setText("Cannot divide by 0"); return; }
                    break;
                case '%': res = num1 % num2; break;
                case '^': res = Math.pow(num1, num2); break;
            }
            result.setText("Result: " + res);
        } else {
            result.setText("Please enter both numbers");
        }
    }
}
