package com.example.mydataapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etUsername, etPassword;
    Button btnLogin, btnCancel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);

        btnLogin = findViewById(R.id.btnLogin);
        btnCancel = findViewById(R.id.btnCancel);

        btnLogin.setOnClickListener(v -> {

            String username = etUsername.getText().toString();
            String password = etPassword.getText().toString();

            if (username.isEmpty() || password.isEmpty()) {

                Toast.makeText(this,
                        "Data tidak boleh kosong",
                        Toast.LENGTH_SHORT).show();

            }
            else if (username.equals("admin")
                    && password.equals("admin123")) {

                SharedPreferences sharedPreferences =
                        getSharedPreferences("login", MODE_PRIVATE);

                SharedPreferences.Editor editor =
                        sharedPreferences.edit();

                editor.putBoolean("isLoggedIn", true);
                editor.apply();

                Intent intent =
                        new Intent(MainActivity.this,
                                DashboardActivity.class);

                startActivity(intent);

                finish();

            }
            else {

                Toast.makeText(this,
                        "Username atau Password salah",
                        Toast.LENGTH_SHORT).show();
            }

        });

        btnCancel.setOnClickListener(v -> {

            etUsername.setText("");
            etPassword.setText("");

        });

    }
}