package com.example.week11;

import java.util.List;


public class MatchRepository extends Repository<Match> {
    public List<Match> filterByTeam(String teamName) {
        return filter(match -> match.getTeam1().equalsIgnoreCase(teamName) || match.getTeam2().equalsIgnoreCase(teamName));
    }
}
