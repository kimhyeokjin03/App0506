package com.example.app0506;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RadioGroup radioGroup = findViewById(R.id.radioGroup);

        /*radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.radioButton) {
                startActivity(new Intent(this, SecondActivity.class));
            } else if (checkedId == R.id.radioButton2) {
                startActivity(new Intent(this, ThirdActivity.class));
            }
        }); */

        RadioButton radioButton = findViewById(R.id.radioButton);
        RadioButton radioButton2 = findViewById(R.id.radioButton2);

        radioButton.setOnClickListener(v -> {
            Button button = findViewById(R.id.button);
            button.setOnClickListener(v1 -> {
                startActivity(new Intent(this, SecondActivity.class));
            });
        });

        radioButton2.setOnClickListener(v -> {
            Button button = findViewById(R.id.button);
            button.setOnClickListener(v1 -> {
                startActivity(new Intent(this, ThirdActivity.class));
            });
        });

        /*button.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
        }); */
    }
}

/*
    Intent intent = new Intent(this, SecondActivity.class); 로 다른 액티비티의 이름을 지정하는 명시적 인텐트 표현
    startActivity(intent);
 */

