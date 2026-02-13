package application.model;

import java.util.List;

public class Actor {
    private int actor_id;
    private String name;
    private List<Movie> movies; 

    public Actor() {
    }

    public Actor(int actor_id, String name) {
        this.actor_id = actor_id;
        this.name = name;
    }
    public Actor( String name) {
        this.name = name;
    }

    
    public Actor(int actor_id, String name, List<Movie> movies) {
        this.actor_id = actor_id;
        this.name = name;
        this.movies = movies;
    }

    public int getActor_id() {
        return actor_id;
    }

    public void setActor_id(int actor_id) {
        this.actor_id = actor_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Movie> getMovies() {
        return movies;
    }

    public void setMovies(List<Movie> movies) {
        this.movies = movies;
    }
}
