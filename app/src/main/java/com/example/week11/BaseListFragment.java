package com.example.week11;

import androidx.fragment.app.Fragment;

/**
 * It defines a common interface so MainActivity can talk to any fragment
 */
public abstract class BaseListFragment extends Fragment {
    
    /**
     * search bar.
     * @param query The text typed by the user.
     */
    public abstract void onSearch(String query);
    
    /**
     * sort
     * @param ascending True for A-Z (or oldest to newest), false for Z-A (newest to oldest).
     */
    public abstract void onSort(boolean ascending);
}
