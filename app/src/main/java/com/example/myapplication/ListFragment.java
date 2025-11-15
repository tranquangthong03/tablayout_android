package com.example.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ListFragment extends Fragment {

    RecyclerView recyclerView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_list, container, false);

        // Khởi tạo RecyclerView
        recyclerView = view.findViewById(R.id.recyclerViewList);

        // Layout dạng LIST (dọc)
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Tạo danh sách dữ liệu demo
        ArrayList<Item> data = new ArrayList<>();
        data.add(new Item(R.drawable.ic_launcher_foreground, "Item 1"));
        data.add(new Item(R.drawable.ic_launcher_foreground, "Item 2"));
        data.add(new Item(R.drawable.ic_launcher_foreground, "Item 3"));
        data.add(new Item(R.drawable.ic_launcher_foreground, "Item 4"));

        // Gắn adapter
        ItemAdapter adapter = new ItemAdapter(data);
        recyclerView.setAdapter(adapter);

        return view;
    }
}

