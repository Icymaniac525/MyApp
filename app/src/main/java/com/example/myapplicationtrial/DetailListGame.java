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

public class DetailListGame extends AppCompatActivity {

    TextView tvDetailInfo;
    TextView tvNamaGame;
    TextView tvGenre;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail_list_game);

        String nama = getIntent().getStringExtra("nama");
        String detail = getIntent().getStringExtra("detail");
        String genre = getIntent().getStringExtra("genre");

        tvNamaGame = (TextView) findViewById(R.id.tvNamaGame);
        tvGenre = (TextView) findViewById(R.id.tvGenre);
        tvDetailInfo = (TextView) findViewById(R.id.tvDetailInfo);

        tvNamaGame.setText(nama);
        tvGenre.setText(genre);
        tvDetailInfo.setText(detail);

    }
}