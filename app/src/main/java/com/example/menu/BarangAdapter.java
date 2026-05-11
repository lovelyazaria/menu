package com.example.menu;

import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class BarangAdapter extends RecyclerView.Adapter<BarangAdapter.ViewHolder> {

    ArrayList<Barang> listBarang;

    public BarangAdapter(ArrayList<Barang> listBarang) {
        this.listBarang = listBarang;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_barang, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Barang barang = listBarang.get(position);

        holder.tvNama.setText(barang.getNama());
        holder.tvStok.setText("Stok: " + barang.getStok());
        holder.tvKelayakan.setText(barang.getKelayakan());

        // KLIK CARD UNTUK UPDATE
        holder.itemView.setOnClickListener(v -> {

            AlertDialog.Builder builder =
                    new AlertDialog.Builder(v.getContext());

            View dialogView = LayoutInflater.from(v.getContext())
                    .inflate(R.layout.dialog_tambah, null);

            EditText etNama =
                    dialogView.findViewById(R.id.etNama);

            EditText etJumlah =
                    dialogView.findViewById(R.id.etJumlah);

            EditText etKelayakan =
                    dialogView.findViewById(R.id.etKelayakan);

            // isi data lama
            etNama.setText(barang.getNama());
            etJumlah.setText(String.valueOf(barang.getStok()));
            etKelayakan.setText(barang.getKelayakan());

            builder.setView(dialogView);

            builder.setTitle("Update Barang");

            builder.setPositiveButton("Simpan", (dialog, which) -> {

                barang.nama =
                        etNama.getText().toString();

                barang.setStok(
                        Integer.parseInt(
                                etJumlah.getText().toString()
                        )
                );

                barang.setKelayakan(
                        etKelayakan.getText().toString()
                );

                notifyItemChanged(position);
            });

            builder.setNegativeButton("Batal", null);

            builder.show();
        });
    }

    @Override
    public int getItemCount() {
        return listBarang.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvNama, tvStok, tvKelayakan;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNama = itemView.findViewById(R.id.tvNama);
            tvStok = itemView.findViewById(R.id.tvStok);
            tvKelayakan = itemView.findViewById(R.id.tvKelayakan);
        }
    }
}