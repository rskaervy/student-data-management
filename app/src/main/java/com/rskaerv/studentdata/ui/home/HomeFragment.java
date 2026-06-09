package com.rskaerv.studentdata.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.rskaerv.studentdata.DataMahasiswa;
import com.rskaerv.studentdata.Mahasiswa;
import com.rskaerv.studentdata.R;

public class HomeFragment extends Fragment {

    EditText etNama, etNim;
    Spinner spJurusan;
    Button btnSimpan;

    @Override
    public View onCreateView(
            LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_home,
                container,
                false
        );

        etNama = view.findViewById(R.id.etNama);
        etNim = view.findViewById(R.id.etNim);
        spJurusan = view.findViewById(R.id.spJurusan);
        btnSimpan = view.findViewById(R.id.btnSimpan);

        String[] jurusan = {
                "Teknik Informatika",
                "Sistem Informasi",
                "Manajemen",
                "Akuntansi"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        getContext(),
                        android.R.layout.simple_spinner_item,
                        jurusan
                );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spJurusan.setAdapter(adapter);

        btnSimpan.setOnClickListener(v -> {

            String nama =
                    etNama.getText().toString();

            String nim =
                    etNim.getText().toString();

            String jurusanDipilih =
                    spJurusan.getSelectedItem().toString();

            Mahasiswa mahasiswa = new Mahasiswa(
                    nama,
                    nim,
                    jurusanDipilih
            );

            DataMahasiswa.listMahasiswa.add(mahasiswa);

            Toast.makeText(
                    getContext(),
                    "Data Berhasil Disimpan",
                    Toast.LENGTH_SHORT
            ).show();

        });

        return view;
    }
}