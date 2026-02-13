package application.model;

import java.util.Date;

public class Rating {
    int user_id;
    int movie_id;
    int rating;
    Date date;

    public Rating() {
    }

    public Rating(int user_id, int movie_id, int rating, Date date) {
        this.user_id = user_id;
        this.movie_id = movie_id;
        this.rating = rating;
        this.date = date;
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

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }
}
