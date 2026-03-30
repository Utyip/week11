package com.example.week11;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PlayerListFragment extends BaseListFragment {
    private PlayerRepository repository;
    private SoccerAdapter<Player> adapter;
    private List<Player> currentList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        
        repository = new PlayerRepository();
        DataProvider<Player> dataProvider = new DataProvider<>();
        List<Player> players = dataProvider.createSamplePlayers();
        for (Player p : players) repository.add(p);
        
        currentList = repository.getAll();
        adapter = new SoccerAdapter<>(currentList, player -> {
            Toast.makeText(getContext(), player.getName() + " (#" + player.getNumber() + ")", Toast.LENGTH_SHORT).show();
        });
        
        recyclerView.setAdapter(adapter);
        return view;
    }

    @Override
    public void onSearch(String query) {
        currentList = repository.filter(p -> 
            p.getName().toLowerCase().contains(query.toLowerCase()) || 
            p.getTeamName().toLowerCase().contains(query.toLowerCase())
        );
        adapter.updateItems(currentList);
    }

    @Override
    public void onSort(boolean ascending) {
        if (ascending) {
            currentList.sort((p1, p2) -> p1.getName().compareToIgnoreCase(p2.getName()));
        } else {
            currentList.sort((p1, p2) -> p2.getName().compareToIgnoreCase(p1.getName()));
        }
        adapter.updateItems(currentList);
    }
}
