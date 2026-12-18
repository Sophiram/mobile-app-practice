package com.example.mobile_app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView tvResult = findViewById(R.id.tvResult);
        EditText etReturnData = findViewById(R.id.etReturnData);
        Button btnSendBack = findViewById(R.id.btnSendBack);

        // ពិនិត្យមើលថាមាន Data បោះមកពី MainActivity ឬអត់
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("USER_NAME")) {
            String receivedName = intent.getStringExtra("USER_NAME");
            tvResult.setText("សូមស្វាគមន៍៖ " + receivedName);
        } else {
            tvResult.setText("SecondActivity (មិនមាន Data បោះមកទេ)");
        }

        // បោះ Data ត្រឡប់ទៅ MainActivity វិញ
        btnSendBack.setOnClickListener(v -> {
            String dataBack = etReturnData.getText().toString().trim();
            Intent returnIntent = new Intent();
            returnIntent.putExtra("RETURN_DATA", dataBack);
            setResult(RESULT_OK, returnIntent);
            finish();
        });
    }
}
