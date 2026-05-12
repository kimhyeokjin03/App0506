package com.example.app0506;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Intent intent = getIntent(); //넘어온 인텐트 받기
        int num1 = intent.getIntExtra("num1", 0);
        int num2 = intent.getIntExtra("num2", 0);
        String operation = intent.getStringExtra("operation");
        int result = 0;
        if (operation.equals("add"))
            result = num1+num2;
        else if (operation.equals("sub"))
            result = num1-num2;
        else if (operation.equals("mul"))
            result = num1*num2;
        else if (operation.equals("div"))
            result = num1/num2;
        EditText editText = findViewById(R.id.editTextText3);
        editText.setText("결과 : " + String.valueOf(result));
        Button button = findViewById(R.id.button5);
        final int finalResult = result;
        button.setOnClickListener(v -> {
            Intent intent1 = new Intent(getApplicationContext(), MainActivity2.class);
            intent1.putExtra("result", finalResult);
            setResult(RESULT_OK, intent1);
            finish();
        });
    }

}