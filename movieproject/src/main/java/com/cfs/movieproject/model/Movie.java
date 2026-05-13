package com.cfs.movieproject.model;

public class Movie {
    private Long id;
    private String name;
    private String genre;
    private Integer Year;
    private double rating;
    private String language;
    public Movie(Long id, String name, String genre, Integer Year, double rating, String language) {

        this.id = id;
        this.name = name;
        this.genre = genre;
        this.Year = Year;
        this.rating = rating;
        this.language = language;
    }
    public Movie(){}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Integer getYear() {
        return Year;
    }

    public void setYear(Integer year) {
        Year = year;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }
}
