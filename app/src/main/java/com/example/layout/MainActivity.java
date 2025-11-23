package com.example.layout;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtEmail, edtPassword;
    Button btnLogin, btnDaftar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnDaftar = findViewById(R.id.btnDaftar);

        // Login
        btnLogin.setOnClickListener(v -> {
            String email = edtEmail.getText().toString().trim();
            String password = edtPassword.getText().toString().trim();

            // Ambil data dari SharedPreferences
            SharedPreferences prefs = getSharedPreferences("USER_DATA", MODE_PRIVATE);
            String savedEmail = prefs.getString("email", "");
            String savedPassword = prefs.getString("password", "");
            String savedNama = prefs.getString("nama", "Sobat");

            if(email.equals(savedEmail) && password.equals(savedPassword)){
                Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show();

                // Masuk ke HomeActivity
                Intent intent = new Intent(MainActivity.this, HomeActivity.class);
                intent.putExtra("nama", savedNama);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Email atau Password salah!", Toast.LENGTH_SHORT).show();
            }
        });

        // Pindah ke halaman register
        btnDaftar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }
}
