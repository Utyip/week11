package com.example.week11;


public interface CustomIterator<T> {
    /**
     * @return true if there are more elements to explore.
     */
    boolean hasNext();

    /**
     * @return The next element in the collection.
     */
    T next();
}
