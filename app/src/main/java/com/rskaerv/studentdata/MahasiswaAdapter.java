package com.rskaerv.studentdata;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MahasiswaAdapter extends RecyclerView.Adapter<MahasiswaAdapter.ViewHolder> {

    ArrayList<Mahasiswa> listMahasiswa;

    public MahasiswaAdapter(ArrayList<Mahasiswa> listMahasiswa) {
        this.listMahasiswa = listMahasiswa;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_mahasiswa,
                        parent,
                        false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        Mahasiswa mahasiswa =
                listMahasiswa.get(position);

        holder.tvNama.setText(mahasiswa.getNama());
        holder.tvNim.setText(mahasiswa.getNim());
        holder.tvJurusan.setText(mahasiswa.getJurusan());
    }

    @Override
    public int getItemCount() {
        return listMahasiswa.size();
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvNama, tvNim, tvJurusan;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNama =
                    itemView.findViewById(R.id.tvNama);

            tvNim =
                    itemView.findViewById(R.id.tvNim);

            tvJurusan =
                    itemView.findViewById(R.id.tvJurusan);
        }
    }
}