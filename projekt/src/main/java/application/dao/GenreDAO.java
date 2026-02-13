package application.dao;
import javax.annotation.PostConstruct;
import javax.sql.DataSource;

import application.model.Actor;
import application.model.Genre;
import application.model.Movie;
import application.model.Review;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.support.JdbcDaoSupport;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Repository
public class GenreDAO extends JdbcDaoSupport {
    @Autowired
    DataSource dataSource;

    @PostConstruct
    private void initialize() {
        setDataSource(dataSource);
    }

    public List<Genre> getGenreByMovie(int movieId){
        String sql = "SELECT * FROM genres, genre_movie WHERE genre_movie.movie_id=? AND genre_movie.genre_id=genres.genre_id";
        List<Map<String, Object>> rows = getJdbcTemplate().queryForList(sql, movieId);

        if (rows.isEmpty()) {
            return null;
        }
        List<Genre> result = new ArrayList<>();
        for (Map<String, Object> row : rows) {
            Genre genre = new Genre();
            genre.setGenre_id((Integer) row.get("genre_id"));
            genre.setName((String) row.get("name"));
            result.add(genre);
        }

        return result;
    }
    public void insertGenre(Genre genre) {
        int nextId = getNextGenreId();
        String sql = "INSERT INTO genres(genre_id, name) VALUES (?, ?)";
        getJdbcTemplate().update(sql, nextId, genre.getName());
    }
    
    public int getNextGenreId() {
        String sql = "SELECT COALESCE(MAX(genre_id), 0) FROM genres";
        Integer maxId = getJdbcTemplate().queryForObject(sql, Integer.class);
        return (maxId != null ? maxId : 0) + 1;
    }
    
    public List<Genre> listGenre(){
        String sql = "SELECT * FROM genres";
        List<Map<String, Object>> rows = getJdbcTemplate().queryForList(sql);

        if (rows.isEmpty()) {
            return null;
        }
        List<Genre> result = new ArrayList<>();
        for (Map<String, Object> row : rows) {
            Genre genre = new Genre();
            genre.setGenre_id((Integer) row.get("genre_id"));
            genre.setName((String) row.get("name"));
            result.add(genre);
        }
        return result;
    }
    
    public void deleteGenre(int genre_id) {
	    String sql = "DELETE FROM genres WHERE genre_id = " + genre_id;
	    getJdbcTemplate().update(sql);
	}
    public void deleteGenreConection(int genre_id) {
	    String sql = "DELETE FROM genre_movie WHERE genre_id = " + genre_id;
	    getJdbcTemplate().update(sql);
	}
    
    
    public void updateGenreMovies(int genreId, List<Integer> movieIds) {
        String deleteSql = "DELETE FROM genre_movie WHERE genre_id = ?";
        getJdbcTemplate().update(deleteSql, genreId);

        String insertSql = "INSERT INTO genre_movie (genre_id, movie_id) VALUES (?, ?)";
        for (Integer movieId : movieIds) {
            getJdbcTemplate().update(insertSql, genreId, movieId);
        }
    }
    public List<Integer> getAssignedMoviesForGenre(int genreId) {
        String sql = "SELECT movie_id FROM genre_movie WHERE genre_id = ?";
        return getJdbcTemplate().queryForList(sql, new Object[]{genreId}, Integer.class);
    }
    public void updateGenreName(int genreId, String name) {
        String sql = "UPDATE genres SET name = ? WHERE genre_id = ?";
        getJdbcTemplate().update(sql, name, genreId);
    }
    public Genre getGenreById(int genreId) {
        String sql = "SELECT genre_id, name FROM genres WHERE genre_id = ?";
        return getJdbcTemplate().queryForObject(sql, new Object[]{genreId}, (rs, rowNum) -> {
            Genre genre = new Genre();
            genre.setGenre_id(genreId);
            genre.setName(rs.getString("name"));
            return genre;
        });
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
    
    public List<Genre> getAllGenres() {
        String sql = "SELECT genre_id, name FROM genres";
        return getJdbcTemplate().query(sql, (rs, rowNum) -> {
            Genre genre = new Genre();
            genre.setGenre_id(rs.getInt("genre_id"));
            genre.setName(rs.getString("name"));
            return genre;
        });
    }
    
    
    
}