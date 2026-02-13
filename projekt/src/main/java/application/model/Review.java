package application.model;

import java.util.Date;

public class Review {
    int user_id;
    int movie_id;
    String description;
    Date date;
    private String movieName; // Új mező a film nevének tárolására


    public Review() {
    }

    public Review(int user_id, int movie_id, String description, Date date) {
        this.user_id = user_id;
        this.movie_id = movie_id;
        this.description = description;
        this.date = date;
    }


    // Getterek és setterek
    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }
    
    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public int getMovie_id() {
        return movie_id;
    }

    public void setMovie_id(int movie_id) {
        this.movie_id = movie_id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }
}
