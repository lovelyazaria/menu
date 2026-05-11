package com.example.menu;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {

    TextView tvJumlahObat, tvJumlahAlat;

    public HomeFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_home,
                container,
                false
        );

        tvJumlahObat =
                view.findViewById(R.id.tvJumlahObat);

        tvJumlahAlat =
                view.findViewById(R.id.tvJumlahAlat);

        updateData();

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();

        updateData();
    }

    private void updateData() {

        tvJumlahObat.setText(
                String.valueOf(
                        GlobalData.listObat.size()
                )
        );

        tvJumlahAlat.setText(
                String.valueOf(
                        GlobalData.listAlat.size()
                )
        );
    }
}