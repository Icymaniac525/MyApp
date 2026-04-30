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

public class Register extends AppCompatActivity {
    EditText txtNama;
    EditText txtEmail;
    EditText txtAlamat;
    EditText txtNoTelp;
    EditText txtPassword;
    EditText txtConPassword;
    Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        txtNama = (EditText) findViewById(R.id.txtNama);
        txtEmail = (EditText) findViewById(R.id.txtEmail);
        txtAlamat = (EditText) findViewById(R.id.txtAlamat);
        txtNoTelp = (EditText) findViewById(R.id.txtNoTelp);
        txtPassword = (EditText) findViewById(R.id.txtPassword);
        txtConPassword = (EditText) findViewById(R.id.txtConPassword);
        btnRegister = (Button) findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nama = txtNama.getText().toString();
                String email = txtEmail.getText().toString();
                String alamat = txtAlamat.getText().toString();
                String noTelp = txtNoTelp.getText().toString();
                String password = txtPassword.getText().toString();
                String conPassword = txtConPassword.getText().toString();

                if (email.equals("guest123@gmail.com") && password.equals("admin") && conPassword.equals(password)) {
                    Toast.makeText(Register.this, "Login Sukses", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(Register.this, ListGame.class);
                    intent.putExtra("nama", nama);
                    intent.putExtra("email", email);
                    intent.putExtra("alamat", alamat);
                    intent.putExtra("noTelp", noTelp);
                    intent.putExtra("password", password);
                    intent.putExtra("conPassword", conPassword);
                    startActivity(intent);
                    finish();;
                } else {
                    Toast.makeText(Register.this, "Gagal Login", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}