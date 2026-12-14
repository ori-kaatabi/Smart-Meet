package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddMeetingActivity extends AppCompatActivity {
    private EditText etName;
    private TextView txtSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_meeting);
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {
                    Insets b = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());
                    v.setPadding(b.left, b.top, b.right, b.bottom);
                    return insets;
                });
        etName = findViewById(R.id.etName);
        txtSummary = findViewById(R.id.txtSummary);
        Button btnSummary = findViewById(R.id.btnSummary);
        btnSummary.setOnClickListener(v -> showSummary());
    }
    private void showSummary() {
        String name = etName.getText().toString().trim();
        if (name.isEmpty()) {
            etName.setError("Enter your name");
            return;
        }
        String summary = "Name: " + name;
        txtSummary.setText(summary);
        Toast.makeText(this, "Summary ready", Toast.LENGTH_SHORT).show();
    }
}
