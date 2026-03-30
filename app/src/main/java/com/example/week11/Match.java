package com.example.week11;

public class Match implements SoccerEntity {
    private String team1, team2, score, league, date, stadium;


    public Match(String team1, String team2, String score, String league, String date, String stadium) {
        if (team1 == null || team2 == null) throw new IllegalArgumentException("Teams cannot be null");
        this.team1 = team1;
        this.team2 = team2;
        this.score = score;
        this.league = league;
        this.date = date;
        this.stadium = stadium;
    }

    @Override public String getId() { return team1 + team2 + date; }
    
    @Override public String getName() { return team1 + " vs " + team2; }
    
    public String getTeam1() { return team1; }
    public String getTeam2() { return team2; }
    public String getScore() { return score; }
    public String getLeague() { return league; }
    public String getDate() { return date; }
    public String getStadium() { return stadium; }
}
