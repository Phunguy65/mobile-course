package com.example.internalexternalstorage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Scanner;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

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

        findViewById(R.id.btnWriteIS).setOnClickListener(this);
        findViewById(R.id.btnReadIS).setOnClickListener(this);
        findViewById(R.id.btnWriteFC).setOnClickListener(this);
        findViewById(R.id.btnReadFC).setOnClickListener(this);
        findViewById(R.id.btnWriteES).setOnClickListener(this);
        findViewById(R.id.btnReadES).setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btnReadIS) {
            String readDataIS = readIS("myfile.txt");
            Toast.makeText(this, "Nội dung file: " + readDataIS, Toast.LENGTH_SHORT).show();
        } else if (id == R.id.btnWriteIS) {
            writeIS("myfile.txt", "Xin chào các bạn!");
        } else if (id == R.id.btnReadFC) {
            String readDataFC = readFC("mycached.cache");
            Toast.makeText(this, "Data cache: " + readDataFC, Toast.LENGTH_SHORT).show();
        } else if (id == R.id.btnWriteFC) {
            writeFC("mycached.cache", "Dữ liệu lưu vào cahce");
        } else if (id == R.id.btnWriteES) {
            writeES("mysdcard.txt", "Dữ liệu lưu vào thẻ nhớ ngoài");
        } else if (id == R.id.btnReadES) {
            String readDataEX = readES("mysdcard.txt");
            Toast.makeText(this, "Data sdcard: " + readDataEX, Toast.LENGTH_SHORT).show();
        }
    }

    private void writeIS(String filename, String data) {
        try (FileOutputStream fos = openFileOutput(filename, Context.MODE_PRIVATE)) {
            fos.write(data.getBytes());
            Toast.makeText(this, "Đã ghi file vào Internal Storage", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String readIS(String filename) {
        try (FileInputStream fin = openFileInput(filename))
        {
            byte[] buffer = new byte[1024];
            int length = 0;
            length = fin.read(buffer);
            return new String(buffer,0,length);

        } catch ( Exception ex ) {
            ex.printStackTrace();
        }
        return null;
    }

    private void writeFC(String filename, String data) {
        File file = new File(getCacheDir(), filename);
        try (FileOutputStream fos = new FileOutputStream(file)) {
            fos.write(data.getBytes());
            Toast.makeText(this, "Đã ghi file vào Cache Storage", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String readFC(String filename) {
        File cacheDir = getCacheDir();
        byte[] buffer = new byte[1024];
        int length = 0;
        try (FileInputStream fin= new FileInputStream(new File(cacheDir,
                filename))){
            length = fin.read(buffer);
            return new String(buffer,0,length);
        } catch ( Exception ex ) {
            ex.printStackTrace();
            Toast.makeText(this, "Error: " + ex.getMessage(),
                    Toast.LENGTH_SHORT).show();
        }
        return null;
    }

    private void writeES(String filename, String data) {
        String sdcard = getExternalFilesDir("") + "/" + filename;
        try {
            OutputStreamWriter writer = new OutputStreamWriter(new
                    FileOutputStream(sdcard));
            writer.write(data);
            writer.close();
            Toast.makeText(this, "Lưu thành công", Toast.LENGTH_SHORT).show();
        } catch ( Exception ex )
        {
            ex.printStackTrace();
        }
    }

    private String readES(String filename) {
        String sdcard = getExternalFilesDir("") + "/" + filename;
        try {
            Scanner scan = new Scanner(new File(sdcard));
            String data="";
            while (scan.hasNext()){
                data = data + scan.nextLine() + "\n";
            }
            scan.close();
            return data;
        } catch ( Exception ex )
        {
            ex.printStackTrace();
        }
        return null;
    }
}
