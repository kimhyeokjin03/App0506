package com.example.app0506;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
    final int ADD = 0;
    final int SUB = 1;
    final int MUL = 2;
    final int DIV = 3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        EditText editText = findViewById(R.id.editTextText);
        EditText editText2 = findViewById(R.id.editTextText2);
        Button button = findViewById(R.id.button4);
        Button button2 = findViewById(R.id.button6);
        Button button3 = findViewById(R.id.button7);
        Button button4 = findViewById(R.id.button8);
        button.setOnClickListener(v -> {
            int num1 = Integer.parseInt(editText.getText().toString());
            int num2 = Integer.parseInt(editText2.getText().toString());
            Intent intent = new Intent(this, ResultActivity.class);
            intent.putExtra("num1", num1);
            intent.putExtra("num2", num2);
            intent.putExtra("operation", "add");
            startActivityForResult(intent, ADD);
        });
        button2.setOnClickListener(v -> {
            int num1 = Integer.parseInt(editText.getText().toString());
            int num2 = Integer.parseInt(editText2.getText().toString());
            Intent intent = new Intent(this, ResultActivity.class);
            intent.putExtra("num1", num1);
            intent.putExtra("num2", num2);
            intent.putExtra("operation", "sub");
            startActivityForResult(intent, SUB);
        });
        button3.setOnClickListener(v -> {
            int num1 = Integer.parseInt(editText.getText().toString());
            int num2 = Integer.parseInt(editText2.getText().toString());
            Intent intent = new Intent(this, ResultActivity.class);
            intent.putExtra("num1", num1);
            intent.putExtra("num2", num2);
            intent.putExtra("operation", "mul");
            startActivityForResult(intent, MUL);
        });
        button4.setOnClickListener(v -> {
            int num1 = Integer.parseInt(editText.getText().toString());
            int num2 = Integer.parseInt(editText2.getText().toString());
            Intent intent = new Intent(this, ResultActivity.class);
            intent.putExtra("num1", num1);
            intent.putExtra("num2", num2);
            intent.putExtra("operation", "div");
            startActivityForResult(intent, DIV);
        });
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == ADD) {
            if (resultCode == RESULT_OK) {
                int result = data.getIntExtra("result", 0);
                EditText editText = findViewById(R.id.editTextText4);
                editText.setText("결과 : " + String.valueOf(result));
            }
        } else if (requestCode == SUB) {
            if (resultCode == RESULT_OK) {
                int result = data.getIntExtra("result", 0);
                EditText editText = findViewById(R.id.editTextText4);
                editText.setText("결과 : "+String.valueOf(result));
            }
        } else if (requestCode == MUL) {
            if (resultCode == RESULT_OK) {
                int result = data.getIntExtra("result", 0);
                EditText editText = findViewById(R.id.editTextText4);
                editText.setText("결과 : "+String.valueOf(result));
            }
        } else if (requestCode == DIV) {
            if (resultCode == RESULT_OK) {
                int result = data.getIntExtra("result", 0);
                EditText editText = findViewById(R.id.editTextText4);
                editText.setText("결과 : "+String.valueOf(result));
            }
        }
    }
}