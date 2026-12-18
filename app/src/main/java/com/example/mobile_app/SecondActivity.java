package com.example.mobile_app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView tvResult = findViewById(R.id.tvResult);

        // ពិនិត្យមើលថាមាន Data បោះមកពី MainActivity ឬអត់
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("USER_NAME")) {
            String receivedName = intent.getStringExtra("USER_NAME");
            tvResult.setText("សូមស្វាគមន៍៖ " + receivedName);
        } else {
            tvResult.setText("SecondActivity (មិនមាន Data បោះមកទេ)");
        }
    }
}
