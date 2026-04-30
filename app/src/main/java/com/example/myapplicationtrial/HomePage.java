package com.example.myapplicationtrial;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class HomePage extends AppCompatActivity {

    TextView txtUsername;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home_page);

//        txtUsername = (TextView) findViewById(R.id.txtUsername);
//        Intent intent = getIntent();
//        String nama = intent.getStringExtra("nama");
//        txtUsername.setText("Hello, " + nama);
        String username = getIntent().getStringExtra("nama");
        txtUsername = (TextView) findViewById(R.id.txtUsername);
        txtUsername.setText("Welcome : " + username);



    }
}