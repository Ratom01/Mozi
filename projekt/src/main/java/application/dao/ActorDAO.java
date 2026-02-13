package application.dao;
import javax.annotation.PostConstruct;
import javax.sql.DataSource;
import application.model.Genre;
import application.model.Movie;
import application.model.User;
import application.model.Actor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.support.JdbcDaoSupport;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class ActorDAO extends JdbcDaoSupport{
    @Autowired
    DataSource dataSource;

    @PostConstruct
    private void initialize() {
        setDataSource(dataSource);
    }
    public List<Actor> getActorByMovie(int movieId){
        String sql = "SELECT * FROM actors, actor_movie WHERE actor_movie.movie_id=? AND actor_movie.actor_id=actors.actor_id";
        List<Map<String, Object>> rows = getJdbcTemplate().queryForList(sql, movieId);

        if (rows.isEmpty()) {
            return null;
        }
        List<Actor> result = new ArrayList<>();
        for (Map<String, Object> row : rows) {
            Actor actor = new Actor();
            actor.setActor_id((Integer) row.get("actor_id"));
            actor.setName((String) row.get("name"));
            result.add(actor);
        }

        return result;
    }
    public Actor getActorById(int actorId) {
        String sql = "SELECT actor_id, name FROM actors WHERE actor_id = ?";
        return getJdbcTemplate().queryForObject(sql, new Object[]{actorId}, (rs, rowNum) -> {
            Actor actor = new Actor();
            actor.setActor_id(rs.getInt("actor_id"));
            actor.setName(rs.getString("name"));
            return actor;
        });
    }
    
    public List<Actor> getActors(){
        String sql = "SELECT * FROM actors";
        List<Map<String, Object>> rows = getJdbcTemplate().queryForList(sql);

        if (rows.isEmpty()) {
            return null;
        }
        List<Actor> result = new ArrayList<>();
        for (Map<String, Object> row : rows) {
            Actor actor = new Actor();
            actor.setActor_id((Integer) row.get("actor_id"));
            actor.setName((String) row.get("name"));
            result.add(actor);
        }

        return result;
    }
    
    public void insertActor(Actor actor) {
        int nextId = getNextActorId();
        String sql = "INSERT INTO actors(actor_id, name) VALUES (?, ?)";
        getJdbcTemplate().update(sql, nextId, actor.getName());
    }
    
    public int getNextActorId() {
        String sql = "SELECT COALESCE(MAX(actor_id), 0) FROM actors";
        Integer maxId = getJdbcTemplate().queryForObject(sql, Integer.class);
        return (maxId != null ? maxId : 0) + 1;
    }
    
    public void deleteActor(int actor_id) {
	    String sql = "DELETE FROM actors WHERE actor_id = " + actor_id;
	    getJdbcTemplate().update(sql);
	}
    public void deleteActorConection(int actor_id) {
	    String sql = "DELETE FROM actor_movie WHERE actor_id = " + actor_id;
	    getJdbcTemplate().update(sql);
	}
    
    public void updateActorMovies(int actorId, List<Integer> movieIds) {
        String deleteSql = "DELETE FROM actor_movie WHERE actor_id = ?";
        getJdbcTemplate().update(deleteSql, actorId);

        String insertSql = "INSERT INTO actor_movie (actor_id, movie_id) VALUES (?, ?)";
        for (Integer movieId : movieIds) {
            getJdbcTemplate().update(insertSql, actorId, movieId);
        }
    }
    public List<Integer> getAssignedMovies(int actorId) {
        String sql = "SELECT movie_id FROM actor_movie WHERE actor_id = ?";
        return getJdbcTemplate().queryForList(sql, new Object[]{actorId}, Integer.class);
    }
    public List<Movie> getAllMovies() {
        String sql = "SELECT movie_id, name FROM movies";
        return getJdbcTemplate().query(sql, (rs, rowNum) -> {
            Movie movie = new Movie();
            movie.setId(rs.getInt("movie_id"));
            movie.setName(rs.getString("name"));
            return movie;
        });
    }
    public void updateActorName(int actorId, String name) {
        String sql = "UPDATE actors SET name = ? WHERE actor_id = ?";
        getJdbcTemplate().update(sql, name, actorId);
    }
    public List<Actor> getActorsWithMovies() {
        String sql = "SELECT a.actor_id, a.name, m.movie_id, m.name AS movie_name FROM actors a JOIN actor_movie am ON a.actor_id = am.actor_id JOIN movies m ON am.movie_id = m.movie_id ORDER BY a.actor_id ASC";

        List<Map<String, Object>> rows = getJdbcTemplate().queryForList(sql);

        Map<Integer, Actor> actorMap = new HashMap<>();
        for (Map<String, Object> row : rows) {
            int actorId = (Integer) row.get("actor_id");
            String actorName = (String) row.get("name");
            int movieId = (Integer) row.get("movie_id");
            String movieName = (String) row.get("movie_name");

            // Színész létrehozása vagy lekérése a mapból
            Actor actor = actorMap.computeIfAbsent(actorId, id -> new Actor(actorId, actorName, new ArrayList<>()));

            // Film hozzáadása a színészhez
            actor.getMovies().add(new Movie(movieId, movieName));
        }

        return new ArrayList<>(actorMap.values());
    }
}
