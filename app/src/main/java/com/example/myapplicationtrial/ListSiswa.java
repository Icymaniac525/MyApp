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

public class ListSiswa extends AppCompatActivity {

    RecyclerView rvlistSiswa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list_siswa);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        rvlistSiswa = (RecyclerView) findViewById(R.id.rvListSiswa);

//        Membuat Array list menggunakan modal SiswaModal
        ArrayList<SiswaModal> listDataSiswa = new ArrayList<>();
//        listDataSiswa.add(new SiswaModal("", "", ""));

        SiswaModal siswa1 = new SiswaModal("Albay", "1", "Jati", R.drawable.arknight_endfield, "Ini profil lengkapnya Albay");
        SiswaModal siswa2 = new SiswaModal("Abdillah", "2", "Ngembal", R.drawable.arknight_endfield, "Ini profil lengkapnya Albay");
//        SiswaModal siswa3 = new SiswaModal("Edgard", "11", "Pati", R.drawable.arknight_endfield);
//        SiswaModal siswa4 = new SiswaModal("Ilham", "20", "Jepara", R.drawable.arknight_endfield);
//        SiswaModal siswa5 = new SiswaModal("Radit", "34", "Jepara", R.drawable.arknight_endfield);
//        SiswaModal siswa6 = new SiswaModal("Hubaib", "18", "Kudus", R.drawable.arknight_endfield);
//        SiswaModal siswa7 = new SiswaModal("Jeremy", "15", "Kudus", R.drawable.arknight_endfield);
//        SiswaModal siswa8 = new SiswaModal("Kitaro", "22", "Kudus", R.drawable.arknight_endfield);
//        SiswaModal siswa9 = new SiswaModal("Dzaiky", "10", "Ploso", R.drawable.arknight_endfield);
//        SiswaModal siswa10 = new SiswaModal("Bhisma", "6", "Kudus", R.drawable.arknight_endfield);

        listDataSiswa.add(siswa1);
        listDataSiswa.add(siswa2);
//        listDataSiswa.add(siswa3);
//        listDataSiswa.add(siswa4);
//        listDataSiswa.add(siswa5);
//        listDataSiswa.add(siswa6);
//        listDataSiswa.add(siswa7);
//        listDataSiswa.add(siswa8);
//        listDataSiswa.add(siswa9);
//        listDataSiswa.add(siswa10);

        AdapterListSiswa adapterListSiswa = new AdapterListSiswa(listDataSiswa, siswa -> {
            Toast.makeText(this, "Hallo " + siswa.getNama(), Toast.LENGTH_SHORT).show();
//            Pindah ke detail siswa
            Intent in = new Intent(ListSiswa.this, DetailListSiswa.class);
            in.putExtra("nama", siswa.getNama());
            in.putExtra("absen", siswa.getAbsen());
            in.putExtra("detail", siswa.getDetailInfo());
            startActivity(in);
            //Lanjut menangkap getExtras di DetailListSiswa
        });

        rvlistSiswa.setLayoutManager(new LinearLayoutManager(this));
        rvlistSiswa.setAdapter(adapterListSiswa);

    }
}