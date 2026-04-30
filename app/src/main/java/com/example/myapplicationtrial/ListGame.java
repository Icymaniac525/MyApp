package com.example.myapplicationtrial;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ListGame extends AppCompatActivity {

    RecyclerView rvlistGame;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        Toast.makeText(this, "Masuk ListGame", Toast.LENGTH_SHORT).show();
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list_game);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        rvlistGame = (RecyclerView) findViewById(R.id.rvListgame);

        ArrayList<GameModal> listDataGame = new ArrayList<>();

        GameModal game1 = new GameModal("Zenless Zone Zero", "Gacha", "Urban Action RPG", R.drawable.arknight_endfield, "Ini adalah game gacha milik Hoyoverse tahun 2024");
        GameModal game2 = new GameModal("Genshin Impact", "Gacha", "Action RPG", R.drawable.arknight_endfield, "Ini adalah game gacha milik Hoyoverse tahun 2020");

        listDataGame.add(game1);
        listDataGame.add(game2);


        AdapterListGame adapterListGame = new AdapterListGame(listDataGame, game -> {
            Toast.makeText(this, "Hallo " + game.getNama(), Toast.LENGTH_SHORT).show();

            Intent in = new Intent(ListGame.this, DetailListGame.class);
            in.putExtra("nama", game.getNama());
            in.putExtra("genre", game.getGenre());
            in.putExtra("detail", game.getDetailInfo());
            startActivity(in);
        });

        rvlistGame.setLayoutManager(new LinearLayoutManager(this));
        rvlistGame.setAdapter(adapterListGame);



    }
}