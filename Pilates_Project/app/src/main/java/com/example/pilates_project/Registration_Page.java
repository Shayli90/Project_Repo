package com.example.pilates_project;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Registration_Page extends AppCompatActivity {

    private Button Register_Button;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Log.d("REG", "on onCreate");
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registration_page);

        Register_Button = findViewById(R.id.RegisterButton);
        Register_Button.setOnClickListener(new View.OnClickListener() {
            @Override // Implementing an anonymous class
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "Registration in progress..", Toast.LENGTH_LONG).show();
                Log.d("REG", "inside onClick");
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

}