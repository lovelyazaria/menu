package com.example.menu;

import android.app.AlertDialog;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class AlatFragment extends Fragment {

    RecyclerView recyclerView;
    FloatingActionButton fabTambah;

    ArrayList<Barang> listBarang = GlobalData.listAlat;
    BarangAdapter adapter;

    public AlatFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_alat, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        fabTambah = view.findViewById(R.id.fabTambah);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(getContext()));

        if (listBarang.isEmpty()) {

            // DATA ALAT UKS
            listBarang.add(new Barang("Termometer Digital", 2, "Baik"));
            listBarang.add(new Barang("Tensimeter", 1, "Baik"));
            listBarang.add(new Barang("Stetoskop", 2, "Baik"));
            listBarang.add(new Barang("Kotak P3K", 3, "Baik"));
            listBarang.add(new Barang("Kursi Roda", 1, "Layak"));
            listBarang.add(new Barang("Tabung Oksigen", 2, "Layak"));
            listBarang.add(new Barang("Timbangan Badan", 1, "Baik"));
            listBarang.add(new Barang("Alat Pengukur Tinggi", 1, "Baik"));
            listBarang.add(new Barang("Gunting Medis", 4, "Layak"));
            listBarang.add(new Barang("Pinset", 3, "Layak"));
            listBarang.add(new Barang("Lampu Pemeriksaan", 1, "Baik"));
            listBarang.add(new Barang("Tempat Tidur Pasien", 2, "Layak"));
            listBarang.add(new Barang("Nebulizer", 1, "Rusak"));
            listBarang.add(new Barang("Thermal Gun", 1, "Rusak Ringan"));

        }
        adapter = new BarangAdapter(listBarang);

        recyclerView.setAdapter(adapter);

        // TOMBOL TAMBAH ALAT
        fabTambah.setOnClickListener(v -> {

            AlertDialog.Builder builder =
                    new AlertDialog.Builder(getContext());

            View dialogView = getLayoutInflater()
                    .inflate(R.layout.dialog_tambah, null);

            EditText etNama =
                    dialogView.findViewById(R.id.etNama);

            EditText etJumlah =
                    dialogView.findViewById(R.id.etJumlah);

            EditText etKelayakan =
                    dialogView.findViewById(R.id.etKelayakan);

            builder.setView(dialogView);

            builder.setTitle("Tambah Alat");

            builder.setPositiveButton("Tambah", (dialog, which) -> {

                String nama =
                        etNama.getText().toString();

                int jumlah =
                        Integer.parseInt(
                                etJumlah.getText().toString()
                        );

                String kelayakan =
                        etKelayakan.getText().toString();

                listBarang.add(
                        new Barang(nama, jumlah, kelayakan)
                );

                adapter.notifyDataSetChanged();
            });

            builder.setNegativeButton("Batal", null);

            builder.show();
        });

        return view;
    }
}