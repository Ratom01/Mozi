package application.dao;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.support.JdbcDaoSupport;
import org.springframework.stereotype.Repository;
import application.model.Rating;
import application.model.Review;


@Repository
public class RatingDAO extends JdbcDaoSupport {
    @Autowired
    DataSource dataSource;
    @PostConstruct
    private void initialize() {
        setDataSource(dataSource);
    }

    public List <Rating> listRating() {
        String sql = "SELECT * FROM ratings";
        List < Map < String, Object >> rows = getJdbcTemplate().queryForList(sql);

        List < Rating > result = new ArrayList < Rating > ();
        for (Map < String, Object > row: rows) {
            Rating rating = new Rating();
            rating.setMovie_id((Integer) row.get("movie_id"));
            rating.setUser_id((Integer) row.get("user_id"));
            rating.setRating((Integer) row.get("rating"));
            rating.setDate((Date) row.get("date"));

            result.add(rating);
        }

        return result;
    }

    public double getAverageRatingByMovieId(int movieId) {
        String sql = "SELECT AVG(rating) FROM ratings WHERE movie_id = ?";
        Double averageRating = getJdbcTemplate().queryForObject(sql, Double.class, movieId);
        return (averageRating != null) ? averageRating : 0.0;
    }
    
    Timestamp timestamp = Timestamp.valueOf(LocalDateTime.now());
    
    // Ellenőrzi, hogy a felhasználó adott-e már értékelést az adott filmre
    public Integer getRatingByUserAndMovie(int userId, int movieId) {
        String sql = "SELECT rating FROM ratings WHERE user_id = ? AND movie_id = ?";
        try {
            return getJdbcTemplate().queryForObject(sql, new Object[]{userId, movieId}, Integer.class);
        } catch (EmptyResultDataAccessException e) {
            return null; // Ha nincs találat, null-t ad vissza
        }
    }

    public Rating getRatingByMovieIdAndUserId(int movieId, int userId) {
        String sql = "SELECT * FROM ratings WHERE movie_id=? AND user_id=?";
        List<Map<String, Object>> rows = getJdbcTemplate().queryForList(sql, movieId, userId);

        if (rows.isEmpty()) {
            return null;
        }

        Map<String, Object> row = rows.get(0);
        Rating rating = new Rating();
        rating.setMovie_id((Integer) row.get("movie_id"));
        rating.setUser_id((Integer) row.get("user_id"));
        rating.setRating((Integer) row.get("rating"));
        rating.setDate((Date) row.get("date"));


        return rating;
    }
    // Értékelés hozzáadása a filmhez
    public void addRating(int userId, int movieId, int rating) {
        String sql = "INSERT INTO ratings (user_id, movie_id, rating, date) VALUES (?, ?, ?, ?)";
        getJdbcTemplate().update(sql, userId, movieId, rating, Timestamp.valueOf(LocalDateTime.now()));
    }

    // Értékelés frissítése a filmhez
    public void updateRating(int userId, int movieId, int rating) {
        String sql = "UPDATE ratings SET rating = ?, date = ? WHERE user_id = ? AND movie_id = ?";
        getJdbcTemplate().update(sql, rating, Timestamp.valueOf(LocalDateTime.now()), userId, movieId);
    }

    public void deleteRating(int movieId, int userId) {
        String sql = "DELETE FROM ratings WHERE movie_id = ? AND user_id = ?";
        getJdbcTemplate().update(sql, movieId, userId);
    }
   

}