package com.example.demo_6;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private WebView webView;
    private EditText editText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        webView = findViewById(R.id.webView);
        editText = findViewById(R.id.editText);

        webView.setWebViewClient(new WebViewClient());
        webView.getSettings().setJavaScriptEnabled(true);
    }

    public void backButton(View view) {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            Toast.makeText(this, "No history to go back", Toast.LENGTH_SHORT).show();
        }
    }

    public void fwdButton(View view) {
        if (webView.canGoForward()) {
            webView.goForward();
        } else {
            Toast.makeText(this, "No history to go forward", Toast.LENGTH_SHORT).show();
        }
    }

    public void reloadButton(View view) {
        webView.reload();
    }

    public void goBack(View view) {
        String url = editText.getText().toString();
        if (url.isEmpty()) {
             Toast.makeText(this, "Please enter a URL", Toast.LENGTH_SHORT).show();
             return;
        }
        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            url = "https://" + url;
        }
        webView.loadUrl(url);
    }
}
