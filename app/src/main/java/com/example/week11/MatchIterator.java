package com.example.week11;

import java.util.List;

/**
 * Implementation of the Iterator Design Pattern for Matches.
 * Allows for sequential access to match data elements.
 */
public class MatchIterator implements CustomIterator<Match> {
    private List<Match> matches;
    private int position = 0;

    public MatchIterator(List<Match> matches) {
        this.matches = matches;
    }


    @Override
    public boolean hasNext() {
        return position < matches.size();
    }


    @Override
    public Match next() {
        return matches.get(position++);
    }
}
