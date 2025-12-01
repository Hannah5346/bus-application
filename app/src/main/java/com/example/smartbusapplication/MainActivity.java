package com.example.smartbusapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText emailInput, passwordInput, phoneInput, codeInput;
    Button getCodeButton, loginButton;
    CheckBox agreementCheckbox;
    TextView agreementText;
    TextView titleText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Load the correct layout file
        setContentView(R.layout.activity_main);

        // Hide the title bar if supported
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Initialize Views
        titleText = findViewById(R.id.titleText);
        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);
        phoneInput = findViewById(R.id.phoneInput);
        codeInput = findViewById(R.id.codeInput);
        getCodeButton = findViewById(R.id.getCodeButton);
        loginButton = findViewById(R.id.loginButton);
        agreementCheckbox = findViewById(R.id.agreementCheckbox);
        agreementText = findViewById(R.id.agreementText);

        // Auto-fill email
        emailInput.setOnClickListener(v -> emailInput.setText("username#skills.org"));

        // Auto-fill password
        passwordInput.setOnClickListener(v -> passwordInput.setText("******"));

        // Agreement Text click behavior
        agreementText.setOnClickListener(v -> {
            Toast.makeText(this, "Navigating to Agreement & Policy page...", Toast.LENGTH_LONG).show();
            agreementCheckbox.setChecked(true);
        });

        // Get Code button logic
        getCodeButton.setOnClickListener(v -> {
            String phoneNumber = phoneInput.getText().toString();
            if (phoneNumber.isEmpty()) {
                Toast.makeText(this, "Please enter a phone number first.", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Verification code sent to " + phoneNumber, Toast.LENGTH_SHORT).show();
            }
        });

        // Login button logic with navigation
        loginButton.setOnClickListener(v -> {
            if (agreementCheckbox.isChecked()) {
                Toast.makeText(this, "Login successful. Navigating to homepage...", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this, HomeActivity.class);
                startActivity(intent);
                finish(); // Optional: prevents returning to login screen
            } else {
                Toast.makeText(this, "Please agree to the Software Agreement & Privacy Policy", Toast.LENGTH_SHORT).show();
            }
        });
    }
}