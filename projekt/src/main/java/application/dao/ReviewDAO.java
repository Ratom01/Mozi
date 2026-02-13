package application.dao;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.support.JdbcDaoSupport;
import org.springframework.stereotype.Repository;
import application.model.Review;
import application.model.User;


@Repository
public class ReviewDAO extends JdbcDaoSupport {
    @Autowired
    DataSource dataSource;

    @PostConstruct
    private void initialize() {
        setDataSource(dataSource);
    }

    public List<Review> listReview() {
        String sql = "SELECT * FROM reviews";
        List<Map<String, Object>> rows = getJdbcTemplate().queryForList(sql);

        List<Review> result = new ArrayList<Review>();
        for (Map<String, Object> row : rows) {
            Review review = new Review();
            review.setMovie_id((Integer) row.get("movie_id"));
            review.setUser_id((Integer) row.get("user_id"));
            review.setDescription((String) row.get("description"));
            review.setDate((Date) row.get("date"));

            result.add(review);
        }

        return result;
    }

    public List<Review> getReviewByID(int ID) {
        String sql = "SELECT * FROM reviews WHERE user_id=?";
        List<Map<String, Object>> rows = getJdbcTemplate().queryForList(sql, ID);

        List<Review> result = new ArrayList<Review>();
        for (Map<String, Object> row : rows) {
            Review review = new Review();
            review.setUser_id((Integer) row.get("user_id"));
            review.setMovie_id((Integer) row.get("movie_id"));
            review.setDescription((String) row.get("description"));
            review.setDate((Date) row.get("date"));
            result.add(review);
        }

        return result;
    }

    public List<Review> getReviewByMovieId(int movieId) {
        String sql = "SELECT * FROM reviews WHERE movie_id=?";
        List<Map<String, Object>> rows = getJdbcTemplate().queryForList(sql, movieId);

        List<Review> result = new ArrayList<>();
        for (Map<String, Object> row : rows) {
            Review review = new Review();
            review.setUser_id((Integer) row.get("user_id"));
            review.setMovie_id((Integer) row.get("movie_id"));
            review.setDescription((String) row.get("description"));
            review.setDate((Date) row.get("date"));
            result.add(review);
        }

        return result;
    }
    // Vélemények törlése és módosítása

    public void deleteReview(int movieId, int userId) {
        String sql = "DELETE FROM reviews WHERE movie_id = ? AND user_id = ?";
        getJdbcTemplate().update(sql, movieId, userId);
    }

    public void updateReview(int movie_id, int user_id, String description) {
        String sql = "UPDATE reviews SET description = ? WHERE movie_id = ? AND user_id = ?";
        getJdbcTemplate().update(sql, description, movie_id, user_id);
    }
    public Review getReviewByMovieIdAndUserId(int movieId, int userId) {
        String sql = "SELECT * FROM reviews WHERE movie_id=? AND user_id=?";
        List<Map<String, Object>> rows = getJdbcTemplate().queryForList(sql, movieId, userId);

        if (rows.isEmpty()) {
            return null;
        }

        Map<String, Object> row = rows.get(0);
        Review review = new Review();
        review.setUser_id((Integer) row.get("user_id"));
        review.setMovie_id((Integer) row.get("movie_id"));
        review.setDescription((String) row.get("description"));
        review.setDate((Date) row.get("date"));

        return review;
    }

    public void createReview(int user_id, int movie_id, String description){
        String sql = "INSERT INTO reviews (user_id, movie_id, description, date) VALUES (?, ?, ?, ?)";
        getJdbcTemplate().update(sql, user_id, movie_id, description, Timestamp.valueOf(LocalDateTime.now()));

    }
    public boolean isReview(int userId, int movieId) {
        String sql = "SELECT COUNT(*) FROM reviews WHERE user_id = ? AND movie_id = ?";
        Integer count = getJdbcTemplate().queryForObject(sql, new Object[]{userId, movieId}, Integer.class);
        return count != null && count > 0;
    }
}