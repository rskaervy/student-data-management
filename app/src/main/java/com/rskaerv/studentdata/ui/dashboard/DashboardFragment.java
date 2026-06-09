package com.rskaerv.studentdata.ui.dashboard;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.rskaerv.studentdata.DataMahasiswa;
import com.rskaerv.studentdata.MahasiswaAdapter;
import com.rskaerv.studentdata.R;

public class DashboardFragment extends Fragment {

    RecyclerView recyclerView;

    @Override
    public View onCreateView(
            LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_dashboard,
                container,
                false
        );

        recyclerView =
                view.findViewById(R.id.recyclerMahasiswa);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(getContext())
        );

        MahasiswaAdapter adapter =
                new MahasiswaAdapter(
                        DataMahasiswa.listMahasiswa
                );

        recyclerView.setAdapter(adapter);

        return view;
    }
}