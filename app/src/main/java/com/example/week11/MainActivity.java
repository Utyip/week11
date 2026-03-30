package com.example.week11;

import android.os.Bundle;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    // A map to store references to the fragments in the ViewPager
    private Map<Integer, BaseListFragment> fragments = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);


        TabLayout tabLayout = findViewById(R.id.tabLayout);
        ViewPager2 viewPager = findViewById(R.id.viewPager);
        SearchView searchView = findViewById(R.id.searchView);
        Button sortButton = findViewById(R.id.sortButton);

        // ViewPager2 setup with a FragmentStateAdapter
        viewPager.setAdapter(new FragmentStateAdapter(this) {
            @NonNull
            @Override
            public Fragment createFragment(int position) {
                BaseListFragment fragment;
                // Create the appropriate fragment based on the tab position
                switch (position) {
                    case 0: fragment = new TeamListFragment(); break;
                    case 1: fragment = new PlayerListFragment(); break;
                    case 2: fragment = new MatchListFragment(); break;
                    default: fragment = new TeamListFragment();
                }
                // Store the fragment in the map for search/sort
                fragments.put(position, fragment);
                return fragment;
            }

            @Override
            public int getItemCount() {
                // Number of tabs
                return 3;
            }
        });

        // Link TabLayout and ViewPager2 using TabLayoutMediator
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            switch (position) {
                case 0: tab.setText("Teams"); break;
                case 1: tab.setText("Players"); break;
                case 2: tab.setText("Matches"); break;
            }
        }).attach();

        // Search functionality with lambda listener
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filterCurrentFragment(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                // Apply filter as the user types
                filterCurrentFragment(newText);
                return true;
            }
        });

        //Sorting functionality (AlertDialog and Lambda)
        sortButton.setOnClickListener(v -> {
            String[] options = {"A to Z", "Z to A"};
            new AlertDialog.Builder(this)
                .setTitle("Sort Order")
                .setItems(options, (dialog, which) -> {
                    // Get the fragment currently displayed in the ViewPager
                    BaseListFragment currentFragment = fragments.get(viewPager.getCurrentItem());
                    if (currentFragment != null) {
                        // which == 0 means "A to Z" selected
                        currentFragment.onSort(which == 0); 
                    }
                })
                .show();
        });
    }

    /**
     * Finds the current visible fragment and passes the search query to it.
     */
    private void filterCurrentFragment(String query) {
        ViewPager2 viewPager = findViewById(R.id.viewPager);
        BaseListFragment currentFragment = fragments.get(viewPager.getCurrentItem());
        if (currentFragment != null) {
            currentFragment.onSearch(query);
        }
    }
}
