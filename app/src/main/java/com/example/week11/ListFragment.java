package com.example.week11;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/**
 * A generic Fragment that can display any list of SoccerEntity objects.
 * This is used for general purpose lists that don't need a specific repository.
 */
public class ListFragment<T extends SoccerEntity> extends BaseListFragment {
    private List<T> items;
    private SoccerAdapter<T> adapter;

    /**
     * Factory method to create a new instance of this fragment with data.
     */
    public static <T extends SoccerEntity> ListFragment<T> newInstance(List<T> items) {
        ListFragment<T> fragment = new ListFragment<>();
        fragment.items = items;
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflates the generic list layout
        View view = inflater.inflate(R.layout.fragment_list, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        // Uses a linear layout manager (vertical scrolling list)
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        
        if (items == null) items = new ArrayList<>();
        // Initialize adapter with an empty lambda for the click listener
        adapter = new SoccerAdapter<>(items, item -> {});
        recyclerView.setAdapter(adapter);
        
        return view;
    }

    @Override
    public void onSearch(String query) {
        // This generic version doesn't have a repository, so search is handled in specific fragments
    }

    /**
     * Requirement: Sorting using Lambda expressions.
     * Sorts the generic list of items by name.
     */
    @Override
    public void onSort(boolean ascending) {
        if (items == null) return;
        if (ascending) {
            // A to Z sorting using lambda
            items.sort((o1, o2) -> o1.getName().compareToIgnoreCase(o2.getName()));
        } else {
            // Z to A sorting using lambda
            items.sort((o1, o2) -> o2.getName().compareToIgnoreCase(o1.getName()));
        }
        // Tell the adapter to refresh the UI with sorted items
        if (adapter != null) {
            adapter.updateItems(items);
        }
    }
}
