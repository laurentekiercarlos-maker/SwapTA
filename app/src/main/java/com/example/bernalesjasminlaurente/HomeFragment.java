package com.example.bernalesjasminlaurente;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private EditText etName, etDescription;
    private Button btnAdd;
    private RecyclerView rvItems;
    private ItemAdapter adapter;
    private List<Item> itemList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        etName = view.findViewById(R.id.et_item_name);
        etDescription = view.findViewById(R.id.et_item_description);
        btnAdd = view.findViewById(R.id.btn_add_item);
        rvItems = view.findViewById(R.id.rv_items);

        itemList = new ArrayList<>();
        // Pre-fill with some data from the reference image
        itemList.add(new Item("Old Laptop", "Working condition, 4GB RAM"));
        itemList.add(new Item("Bike Helmet", "Like new, adjustable size"));
        itemList.add(new Item("Guitar", "Acoustic guitar, great sound"));
        itemList.add(new Item("Textbooks", "Various math and science books"));

        adapter = new ItemAdapter(itemList);
        rvItems.setLayoutManager(new LinearLayoutManager(getContext()));
        rvItems.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String description = etDescription.getText().toString().trim();

            if (!name.isEmpty() && !description.isEmpty()) {
                itemList.add(0, new Item(name, description));
                adapter.notifyItemInserted(0);
                rvItems.scrollToPosition(0);
                etName.setText("");
                etDescription.setText("");
            }
        });

        return view;
    }
}