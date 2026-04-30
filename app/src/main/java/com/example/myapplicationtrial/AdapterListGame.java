package com.example.myapplicationtrial;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AdapterListGame extends RecyclerView.Adapter<AdapterListGame.ViewHolder> {

    private List<GameModal> listGame;

    // Object Listerner untuk menyambungkan ke activity
    private AdapterListGame.OnItemClickListener listener;

    // Interface class yang dipakai di activity
    public interface OnItemClickListener {
        void onItemClick(GameModal game);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNamaGame;
        TextView tvGenre;
        TextView tvGameType;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNamaGame = itemView.findViewById(R.id.tvNamaGame);
            tvGenre = itemView.findViewById(R.id.tvGenre);
            tvGameType = itemView.findViewById(R.id.tvGameType);

            tvNamaGame.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int posisi = getAdapterPosition();
                    listener.onItemClick(listGame.get(posisi));
                }
            });
        }
    }

    public AdapterListGame(List<GameModal> listDataGame, AdapterListGame.OnItemClickListener listener) {
        this.listGame = listDataGame;
        this.listener = listener;
    }

    @NonNull
    @Override
    public AdapterListGame.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        //konek atau menyambungkan layout ke adapter
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_adapter_list_game, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        String nama = listGame.get(position).getNama();
        holder.tvNamaGame.setText(nama);

        String genre = listGame.get(position).getGenre();
        holder.tvGenre.setText(genre);

        String gameType = listGame.get(position).getGameType();
        holder.tvGameType.setText(gameType);
    }

    @Override
    public int getItemCount() {
        return listGame.size();
    }

}