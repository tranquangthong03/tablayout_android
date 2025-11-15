package com.example.myapplication;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;

public class GridFragment extends Fragment {

    RecyclerView recyclerView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_grid, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewGrid);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2)); // 2 cột

        ArrayList<Item> data = new ArrayList<>();
        data.add(new Item(R.drawable.ic_launcher_foreground, "Photo 1"));
        data.add(new Item(R.drawable.ic_launcher_foreground, "Photo 2"));
        data.add(new Item(R.drawable.ic_launcher_foreground, "Photo 3"));
        data.add(new Item(R.drawable.ic_launcher_foreground, "Photo 4"));

        ItemAdapter adapter = new ItemAdapter(data);
        recyclerView.setAdapter(adapter);

        return view;
    }
}

