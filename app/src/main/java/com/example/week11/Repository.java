package com.example.week11;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Repository<T extends SoccerEntity> {
    // The internal list that stores the data
    protected List<T> items = new ArrayList<>();

    public void add(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Cannot add null item to repository");
        }
        items.add(item);
    }


    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    /**
     * @param predicate A lambda expression
     * @return list of items
     */
    public List<T> filter(Predicate<T> predicate) {

        return items.stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }

    public void clear() {
        items.clear();
    }
}
