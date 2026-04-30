package com.example.myapplicationtrial;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ConfirmRegister extends AppCompatActivity {

    TextView txtNama;
    TextView txtEmail;
    TextView txtAlamat;
    TextView txtNoTelp;
    TextView txtPassword;
    TextView txtConPassword;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_confirm_register);

        txtNama = (TextView) findViewById(R.id.txtNama);
        txtEmail = (TextView) findViewById(R.id.txtEmail);
        txtAlamat = (TextView) findViewById(R.id.txtAlamat);
        txtNoTelp = (TextView) findViewById(R.id.txtNoTelp);
        txtPassword = (TextView) findViewById(R.id.txtPassword);
        txtConPassword = (TextView) findViewById(R.id.txtConPassword);

        String a = getIntent().getStringExtra("nama");
        String b = getIntent().getStringExtra("email");
        String c = getIntent().getStringExtra("alamat");
        String d = getIntent().getStringExtra("noTelp");
        String e = getIntent().getStringExtra("password");
        String f = getIntent().getStringExtra("conPassword");

        txtNama.setText("Welocme : " + a);
        txtEmail.setText("E-mail : " + b);
        txtAlamat.setText("Alamat : " + c);
        txtNoTelp.setText("No.Telp : " + d);
        txtPassword.setText("Password : " + e);
        txtConPassword.setText("Confirm Password :" + f);



    }
}