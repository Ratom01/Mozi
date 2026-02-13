package application.dao;

import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.support.JdbcDaoSupport;
import org.springframework.stereotype.Repository;
import application.model.Favorite;


@Repository
public class FavoriteDAO extends JdbcDaoSupport {
    @Autowired
    DataSource dataSource;
    @PostConstruct
    private void initialize() {
        setDataSource(dataSource);
    }

    public List <Favorite> listFavorite() {
        String sql = "SELECT * FROM favorites";
        List < Map < String, Object >> rows = getJdbcTemplate().queryForList(sql);

        List < Favorite > result = new ArrayList < Favorite > ();
        for (Map < String, Object > row: rows) {
            Favorite favorite = new Favorite();
            favorite.setMovie_id((Integer) row.get("movie_id"));
            favorite.setUser_id((Integer) row.get("user_id"));

            result.add(favorite);
        }

        return result;
    }
    public boolean isFavorite(int userId, int movieId) {
        String sql = "SELECT COUNT(*) FROM favorites WHERE user_id = ? AND movie_id = ?";
        Integer count = getJdbcTemplate().queryForObject(sql, new Object[]{userId, movieId}, Integer.class);
        return count != null && count > 0;
    }


    public void addFavorite(int userId, int movieId) {
        String sql = "INSERT INTO favorites (user_id, movie_id) VALUES (?, ?)";
        getJdbcTemplate().update(sql, userId, movieId);
    }


    public void removeFavorite(int userId, int movieId) {
        String sql = "DELETE FROM favorites WHERE user_id = ? AND movie_id = ?";
        getJdbcTemplate().update(sql, userId, movieId);
    }

}