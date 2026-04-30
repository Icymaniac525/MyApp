package com.example.myapplicationtrial;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText edUsername;
    EditText edPassword;
    Button btnLogin;

    Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
//Menyambungkan objek ke widget di layout set
        edUsername = (EditText) findViewById(R.id.edUsername);
        edPassword = (EditText) findViewById(R.id.edPassword);
        btnLogin = (Button) findViewById(R.id.btnLogin);
        btnRegister = (Button) findViewById(R.id.btnRegister);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                Check apakah usernama dan passwordnya admin
                String username = edUsername.getText().toString();
                String password = edPassword.getText().toString();
                if (username.equals("Admin") && password.equals("Admin")){
//                 Sukses
                    Toast.makeText(MainActivity.this, "Sukses login", Toast.LENGTH_SHORT).show();
//                    startActivity(new Intent(MainActivity.this, HomePage.class).putExtra("nama", username));
                    Intent intent = new Intent(MainActivity.this, HomePage.class);
                    intent.putExtra("nama", username);
                    finish();
                    startActivity(intent);
                } else {
//                 Gagal
                    Toast.makeText(MainActivity.this, "Gagal login", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, Login.class));
            }
        });

    }
}