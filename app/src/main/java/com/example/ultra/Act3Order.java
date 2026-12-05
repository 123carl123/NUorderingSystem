package com.example.ultra;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Act3Order extends AppCompatActivity {

    EditText etUsername, etPassword;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.act3order);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {

            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (username.equals("student") && password.equals("12345")) {
                Intent intent = new Intent(
                        Act3Order.this, Act3Dash.class);
                intent.putExtra("username", username);
                startActivity(intent);
                Toast.makeText(Act3Order.this, "Login Successful!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(Act3Order.this, "Invalid username or password.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}