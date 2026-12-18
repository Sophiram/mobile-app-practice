package com.example.mobile_app;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvReturnResult;

    // ៣. ចាំទទួល Data ត្រឡប់មកពី SecondActivity វិញ
    private final ActivityResultLauncher<Intent> resultLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    String returnedData = result.getData().getStringExtra("RETURN_DATA");
                    tvReturnResult.setText("ទិន្នន័យពី Screen 2៖ " + returnedData);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etInput = findViewById(R.id.etInput);
        Button btnNoData = findViewById(R.id.btnNoData);
        Button btnSendData = findViewById(R.id.btnSendData);
        Button btnGetResult = findViewById(R.id.btnGetResult);
        Button btnOpenWeb = findViewById(R.id.btnOpenWeb);
        tvReturnResult = findViewById(R.id.tvReturnResult);

        // ១. Explicit Intent មិនទាន់បោះ Data
        btnNoData.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            startActivity(intent);
        });

        // ២. Explicit Intent បោះ Data (putExtra)
        btnSendData.setOnClickListener(v -> {
            String name = etInput.getText().toString().trim();
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("USER_NAME", name);
            startActivity(intent);
        });

        // ៣. បើក SecondActivity ដើម្បីទទួល Data ត្រឡប់មកវិញ
        btnGetResult.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            resultLauncher.launch(intent);
        });

        // ៤. Implicit Intent បោះ Data ទៅ Website
        btnOpenWeb.setOnClickListener(v -> {
            String query = etInput.getText().toString().trim();
            String url = query.isEmpty()
                    ? "https://elearning.aeu.cloud"
                    : "https://www.google.com/search?q=" + Uri.encode(query);
            Intent webIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(webIntent);
        });
    }
}