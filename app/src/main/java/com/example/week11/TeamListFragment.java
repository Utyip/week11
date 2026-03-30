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

public class TeamListFragment extends BaseListFragment {
    private TeamRepository repository;
    private SoccerAdapter<Team> adapter;
    private List<Team> currentList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        
        repository = new TeamRepository();
        DataProvider<Team> dataProvider = new DataProvider<>();
        List<Team> teams = dataProvider.createSampleTeams();
        for (Team t : teams) repository.add(t);
        
        currentList = repository.getAll();
        
        adapter = new SoccerAdapter<>(currentList, team -> {
            Toast.makeText(getContext(), "Selected: " + team.getName() + " from " + team.getCountry(), Toast.LENGTH_SHORT).show();
        });
        
        recyclerView.setAdapter(adapter);
        return view;
    }

    @Override
    public void onSearch(String query) {
        currentList = repository.filter(team -> 
            team.getName().toLowerCase().contains(query.toLowerCase()) || 
            team.getLeague().toLowerCase().contains(query.toLowerCase())
        );
        adapter.updateItems(currentList);
    }

    @Override
    public void onSort(boolean ascending) {
        if (ascending) {
            currentList.sort((t1, t2) -> t1.getName().compareToIgnoreCase(t2.getName()));
        } else {
            currentList.sort((t1, t2) -> t2.getName().compareToIgnoreCase(t1.getName()));
        }
        adapter.updateItems(currentList);
    }
}
