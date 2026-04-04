package com.example.demo_5;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ToggleButton;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ToggleButton toggleButton = findViewById(R.id.toggleButton);
        LinearLayout mainLayout = findViewById(R.id.main);

        mainLayout.setBackgroundColor(Color.parseColor("#4CAF50")); // Màu xanh lá

        toggleButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    mainLayout.setBackgroundColor(Color.parseColor("#F44336")); // Màu đỏ khi ON
                } else {
                    mainLayout.setBackgroundColor(Color.parseColor("#4CAF50")); // Màu xanh lá khi OFF
                }
            }
        });
    }
}
