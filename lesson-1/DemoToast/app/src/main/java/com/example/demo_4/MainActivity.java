package com.example.demo_4;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    Button btnListener;
    Button btnAnonymous;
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

        // Method 2: Implements OnClickListener
        btnListener = findViewById(R.id.btnToastListener);
        btnListener.setOnClickListener(this);

        // Method 3: Anonymous Inner Class
        btnAnonymous = findViewById(R.id.btnToastAnonymous);
        btnAnonymous.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Toast from Anonymous Class", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Method 1: Called from XML
    public void showToastXml(View view) {
        Toast.makeText(this, "Toast from XML onClick", Toast.LENGTH_SHORT).show();
    }

    // Method 2: Implements OnClickListener
    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btnToastListener) {
            Toast.makeText(this, "Toast from OnClickListener Interface", Toast.LENGTH_SHORT).show();
        }
    }
}