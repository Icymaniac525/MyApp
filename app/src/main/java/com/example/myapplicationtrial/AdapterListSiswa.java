package com.example.myapplicationtrial;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AdapterListSiswa extends RecyclerView.Adapter<AdapterListSiswa.ViewHolder> {

    private List<SiswaModal> listSiswa;

    // Object Listerner untuk menyambungkan ke activity
    private OnItemClickListener listener;

    // Interface class yang dipakai di activity
    public interface OnItemClickListener {
        void onItemClick(SiswaModal siswa);
    }

    //ViewHolder
    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNamaSiswa;
        TextView tvAbsen;
        TextView tvAlamat;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNamaSiswa = itemView.findViewById(R.id.tvNamaSiswa);
            tvAbsen = itemView.findViewById(R.id.tvAbsen);
            tvAlamat = itemView.findViewById(R.id.tvAlamat);

            tvNamaSiswa.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int posisi = getAdapterPosition();
                    listener.onItemClick(listSiswa.get(posisi));
                }
            });
        }
    }

    // Constructor
    public AdapterListSiswa(List<SiswaModal> listDataSiswa, OnItemClickListener listener) {
        this.listSiswa = listDataSiswa;
        this.listener = listener;
    }


    @NonNull
    @Override
    public AdapterListSiswa.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        //konek atau menyambungkan layout ke adapter
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_siswa_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterListSiswa.ViewHolder holder, int position) {
        String nama = listSiswa.get(position).getNama();
        holder.tvNamaSiswa.setText(nama);

        String absen = listSiswa.get(position).getAbsen();
        holder.tvAbsen.setText(absen);

        String alamat = listSiswa.get(position).getAlamat();
        holder.tvAlamat.setText(alamat);

        holder.itemView.setOnClickListener(v -> {
            listener.onItemClick(listSiswa.get(position));
        });
    }


    @Override
    public int getItemCount() {
        return listSiswa.size();
    }
}
