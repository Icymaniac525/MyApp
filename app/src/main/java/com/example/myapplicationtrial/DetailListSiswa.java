package com.example.myapplicationtrial;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;



public class DetailListSiswa extends AppCompatActivity {

    TextView tvDetailInfo;
    TextView tvNamaSiswa;
    TextView tvAbsen;
    RecyclerView rvDetailSiswa;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail_list_siswa);

        String nama = getIntent().getStringExtra("nama");
        String detail = getIntent().getStringExtra("detail");
        String absen = getIntent().getStringExtra("absen");


        tvNamaSiswa = (TextView) findViewById(R.id.tvNamaSiswa);
        tvAbsen = (TextView) findViewById(R.id.tvAbsen);
        tvDetailInfo = (TextView) findViewById(R.id.tvDetailInfo);

        tvNamaSiswa.setText(nama);
        tvAbsen.setText(absen);
        tvDetailInfo.setText(detail);



    }

}