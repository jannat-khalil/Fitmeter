package com.devduos.bmicalculator;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;

public class ForgotPasswordActivity extends AppCompatActivity {

    private EditText editEmail;
    private MaterialButton btnReset;
    private TextView txtLogin;
    private ImageView btnBack;

    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        // Initialize database helper
        databaseHelper = new DatabaseHelper(this);

        // Initialize views
        initViews();

        // Set up animations
        setupAnimations();

        // Set up click listeners
        setupClickListeners();
    }

    private void initViews() {
        editEmail = findViewById(R.id.editEmail);
        btnReset = findViewById(R.id.btnReset);
        txtLogin = findViewById(R.id.txtLogin);
        btnBack = findViewById(R.id.btnBack);
    }

    private void setupAnimations() {
        Animation fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in);
        fadeIn.setDuration(1000);

        editEmail.startAnimation(fadeIn);
        btnReset.startAnimation(fadeIn);
    }

    private void setupClickListeners() {
        // Back button click
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        // Reset button click
        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                performReset();
            }
        });

        // Login link click
        txtLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            }
        });
    }

    private void performReset() {
        String email = editEmail.getText().toString().trim();

        // Validate email
        if (TextUtils.isEmpty(email)) {
            editEmail.setError("Email is required");
            editEmail.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            editEmail.setError("Please enter a valid email");
            editEmail.requestFocus();
            return;
        }

        // Check if email exists
        if (databaseHelper.checkEmail(email)) {
            // In a real app, you would send an email with password reset link
            // For now, we just show a success message
            Toast.makeText(this, 
                "Password reset instructions have been sent to your email!", 
                Toast.LENGTH_LONG).show();
            
            // Go back to login
            finish();
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        } else {
            editEmail.setError("Email not registered");
            editEmail.requestFocus();
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }
}
