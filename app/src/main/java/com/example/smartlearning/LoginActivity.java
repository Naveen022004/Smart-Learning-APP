package com.example.smartlearning;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        EditText name = findViewById(R.id.nameInput);
        EditText email = findViewById(R.id.emailInput);
        Button signIn = findViewById(R.id.signInButton);
        signIn.setOnClickListener(v -> {
            String enteredName = name.getText().toString().trim();
            String enteredEmail = email.getText().toString().trim();
            if (enteredName.isEmpty()) {
                name.setError("Enter your name");
                return;
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(enteredEmail).matches()) {
                email.setError("Enter a valid email address");
                return;
            }
            getSharedPreferences("smart_learning", MODE_PRIVATE).edit()
                    .putBoolean("signed_in", true).putString("user_name", enteredName)
                    .putString("user_email", enteredEmail).apply();
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }
}
