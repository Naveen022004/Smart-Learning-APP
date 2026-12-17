package com.example.smartlearning;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        if (getSharedPreferences("smart_learning", MODE_PRIVATE).getBoolean("signed_in", false)) {
            openDashboard();
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                if (!isFinishing()) startActivity(new Intent(this, LoginActivity.class));
                finish();
            }, 700);
        }
    }
    private void openDashboard() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}
