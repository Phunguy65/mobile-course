package com.example.demoadvancedgridview;

import android.os.Bundle;

import android.widget.GridView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    GridView gridView;
    ImageGridViewAdapter adapter;
    
    ArrayList<ImageItem> imageItems;
    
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
        gridView = findViewById(R.id.gridView);

        imageItems = new ArrayList<>();
        imageItems.add(new ImageItem(R.drawable.android_1, "Hình 1"));
        imageItems.add(new ImageItem(R.drawable.android_2, "Hình 2"));
        imageItems.add(new ImageItem(R.drawable.android_3, "Hình 3"));
        imageItems.add(new ImageItem(R.drawable.android_4, "Hình 4"));
        imageItems.add(new ImageItem(R.drawable.android_5, "Hình 5"));
        imageItems.add(new ImageItem(R.drawable.android_6, "Hình 6"));
        imageItems.add(new ImageItem(R.drawable.android_7, "Hình 7"));
        imageItems.add(new ImageItem(R.drawable.android_8, "Hình 8"));
        imageItems.add(new ImageItem(R.drawable.android_9, "Hình 9"));
        
        adapter = new ImageGridViewAdapter(this, R.layout.dong_hinh_anh, imageItems);
        
        gridView.setAdapter(adapter);
    }
}