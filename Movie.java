package com.example.movieexplorer;

/** Model class that represents one movie in the internal data source. */
public class Movie {

    private final int id;
    private String title;
    private final int year;
    private final double rating;
    private final String genre;
    private final String category;
    private final String description;
    private boolean favourite;

    public Movie(int id, String title, int year, double rating,
                 String genre, String category, String description) {
        this.id = id;
        this.title = title;
        this.year = year;
        this.rating = rating;
        this.genre = genre;
        this.category = category;
        this.description = description;
        this.favourite = false;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public int getYear() { return year; }
    public double getRating() { return rating; }
    public String getGenre() { return genre; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public boolean isFavourite() { return favourite; }
    public void setFavourite(boolean favourite) { this.favourite = favourite; }
}
