package com.example.week11;

public class Player implements SoccerEntity {
    private String name;
    private int age;
    private String country;
    private String position;
    private String teamName;
    private int number;

    public Player(String name, int age, String country, String position, String teamName, int number) {
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Name cannot be empty");
        if (age < 0) throw new IllegalArgumentException("Age cannot be negative");
        this.name = name;
        this.age = age;
        this.country = country;
        this.position = position;
        this.teamName = teamName;
        this.number = number;
    }

    // Returns a unique ID based on name and jersey number
    @Override public String getId() { return name + number; }
    
    // Returns the player's name (used for display and sorting)
    @Override public String getName() { return name; }
    
    // Getters for player-specific details
    public int getAge() { return age; }
    public String getCountry() { return country; }
    public String getPosition() { return position; }
    public String getTeamName() { return teamName; }
    public int getNumber() { return number; }
}
