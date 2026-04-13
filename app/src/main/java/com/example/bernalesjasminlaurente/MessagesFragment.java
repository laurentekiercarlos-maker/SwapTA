package com.example.bernalesjasminlaurente;

import android.graphics.Color;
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
import java.util.List;

public class MessagesFragment extends Fragment {

    private RecyclerView rvMessages;
    private MessageAdapter adapter;
    private List<Message> messageList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_messages, container, false);

        rvMessages = view.findViewById(R.id.rv_messages);
        messageList = new ArrayList<>();

        // Updated data with Jehan
        messageList.add(new Message("Jehan", "Is the bike helmet still available?", "2h ago", Color.parseColor("#4CAF50")));
        messageList.add(new Message("Mary", "Sure, we can trade the guitar for textbooks.", "4h ago", Color.parseColor("#7E57C2")));
        messageList.add(new Message("Alex", "I'm interested in your old laptop.", "Yesterday", Color.parseColor("#FFA726")));
        messageList.add(new Message("Sarah", "I have a camera you might like to trade.", "Yesterday", Color.parseColor("#42A5F5")));

        adapter = new MessageAdapter(messageList, message -> {
            // Navigate to ChatFragment
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, ChatFragment.newInstance(message.getSender()))
                    .addToBackStack(null)
                    .commit();
        });

        rvMessages.setLayoutManager(new LinearLayoutManager(getContext()));
        rvMessages.setAdapter(adapter);

        return view;
    }
}