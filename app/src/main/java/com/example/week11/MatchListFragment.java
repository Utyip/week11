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

public class MatchListFragment extends BaseListFragment {
    private MatchRepository repository;
    private SoccerAdapter<Match> adapter;
    private List<Match> currentList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        
        repository = new MatchRepository();
        DataProvider<Match> dataProvider = new DataProvider<>();
        List<Match> matches = dataProvider.createSampleMatches();
        for (Match m : matches) repository.add(m);
        
        currentList = repository.getAll();
        adapter = new SoccerAdapter<>(currentList, match -> {
            Toast.makeText(getContext(), match.getTeam1() + " vs " + match.getTeam2(), Toast.LENGTH_SHORT).show();
        });
        
        recyclerView.setAdapter(adapter);
        return view;
    }

    @Override
    public void onSearch(String query) {
        currentList = repository.filter(m -> 
            m.getTeam1().toLowerCase().contains(query.toLowerCase()) || 
            m.getTeam2().toLowerCase().contains(query.toLowerCase()) ||
            m.getLeague().toLowerCase().contains(query.toLowerCase())
        );
        adapter.updateItems(currentList);
    }

    @Override
    public void onSort(boolean ascending) {
        // Sort matches by date (ascending or descending)
        if (ascending) {
            currentList.sort((m1, m2) -> m1.getDate().compareTo(m2.getDate()));
        } else {
            currentList.sort((m1, m2) -> m2.getDate().compareTo(m1.getDate()));
        }
        adapter.updateItems(currentList);
    }
}
