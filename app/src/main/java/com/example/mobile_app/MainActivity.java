package com.example.mobile_app;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etInput = findViewById(R.id.etInput);
        Button btnNoData = findViewById(R.id.btnNoData);
        Button btnSendData = findViewById(R.id.btnSendData);
        Button btnOpenWeb = findViewById(R.id.btnOpenWeb);

        // ១. Explicit Intent មិនទាន់បោះ Data
        btnNoData.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            startActivity(intent);
        });

        // ២. Explicit Intent បោះ Data (putExtra)
        btnSendData.setOnClickListener(v -> {
            String name = etInput.getText().toString().trim();
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("USER_NAME", name); // ដាក់ទិន្នន័យទៅជាមួយ Key = "USER_NAME"
            startActivity(intent);
        });

        // ៣. Implicit Intent បោះ Data ទៅ Website
        btnOpenWeb.setOnClickListener(v -> {
            String query = etInput.getText().toString().trim();
            String url = query.isEmpty() ? "https://elearning.aeu.cloud" : "https://www.google.com/search?q=" + Uri.encode(query);
            Intent webIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(webIntent);
        });
    }
}
