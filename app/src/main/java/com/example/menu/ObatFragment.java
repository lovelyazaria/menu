package com.example.menu;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class ObatFragment extends Fragment {

    RecyclerView recyclerView;
    FloatingActionButton fabTambah;

    ArrayList<Barang> listBarang = GlobalData.listObat;
    BarangAdapter adapter;

    public ObatFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_obat, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        fabTambah = view.findViewById(R.id.fabTambah);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(getContext()));

        if (listBarang.isEmpty()) {

            // DATA OBAT
            listBarang.add(new Barang("Paracetamol", 20, "Layak"));
            listBarang.add(new Barang("Betadine", 15, "Layak"));
            listBarang.add(new Barang("Promag", 10, "Layak"));
            listBarang.add(new Barang("Bodrex", 8, "Layak"));
            listBarang.add(new Barang("Paramex", 12, "Layak"));
            listBarang.add(new Barang("Antimo", 7, "Layak"));
            listBarang.add(new Barang("Amoxicillin", 5, "Layak"));
            listBarang.add(new Barang("CTM", 11, "Layak"));
            listBarang.add(new Barang("Oralit", 18, "Layak"));
            listBarang.add(new Barang("Vitamin C", 25, "Layak"));
            listBarang.add(new Barang("Ibuprofen", 9, "Layak"));
            listBarang.add(new Barang("Salep Kulit", 4, "Layak"));
            listBarang.add(new Barang("Obat Tetes Mata", 6, "Layak"));
            listBarang.add(new Barang("Minyak Kayu Putih", 10, "Layak"));
            listBarang.add(new Barang("Hansaplast", 30, "Layak"));
            listBarang.add(new Barang("Masker Medis", 50, "Layak"));
            listBarang.add(new Barang("Alcohol Swab", 40, "Layak"));
            listBarang.add(new Barang("Hand Sanitizer", 8, "Layak"));
            listBarang.add(new Barang("Perban Elastis", 3, "Hampir Habis"));
            listBarang.add(new Barang("Sarung Tangan Medis", 2, "Hampir Habis"));

        }
        adapter = new BarangAdapter(listBarang);

        recyclerView.setAdapter(adapter);

        // TOMBOL TAMBAH BARANG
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

            builder.setTitle("Tambah Obat");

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