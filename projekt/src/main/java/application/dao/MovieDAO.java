package application.dao;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.sql.DataSource;
import org.springframework.jdbc.core.RowMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.support.JdbcDaoSupport;
import org.springframework.stereotype.Repository;
import application.model.Movie;

@Repository
public class MovieDAO extends JdbcDaoSupport {

  @Autowired
  DataSource dataSource;


  @PostConstruct
  private void initialize() {
    setDataSource(dataSource);
  }
  
  public List<Movie> searchMovies(String keyword) {
	  String sql = "SELECT movie_id, name, time, release, director, description, season, episode FROM movies WHERE " +
	             "LOWER(name) LIKE LOWER(?) OR " +
	             "LOWER(description) LIKE LOWER(?) OR " +
	             "LOWER(director) LIKE LOWER(?)";

	String searchKeyword = "%" + keyword.toLowerCase() + "%";
	return getJdbcTemplate().query(sql, new Object[]{searchKeyword, searchKeyword, searchKeyword}, movieRowMapper());

  }
  public List<Movie> getTopMoviesByGenre(String genre) {
	    String sql = """
	       SELECT m.movie_id, m.name, m.director, m.release, m.time, m.description, 
       m.season, m.episode, g.name AS genre_name, 
       COALESCE(AVG(r.rating), 0) AS avg_rating, m.image
FROM movies m
JOIN genre_movie gm ON m.movie_id = gm.movie_id
JOIN genres g ON g.genre_id = gm.genre_id
LEFT JOIN ratings r ON m.movie_id = r.movie_id
WHERE g.name = ?
GROUP BY m.movie_id, m.name, m.director, m.release, m.time, m.description, 
         m.season, m.episode, g.name, m.image
ORDER BY avg_rating DESC
LIMIT 3;
	    """;
	    return getJdbcTemplate().query(sql, new Object[]{genre}, movieRowMapper());
	}
	public List<String> getAllGenres() {
		String sql = "SELECT name FROM genres";
		return getJdbcTemplate().queryForList(sql, String.class);
	}



	private RowMapper<Movie> movieRowMapper() {
	    return (rs, rowNum) -> {
	        Movie movie = new Movie();
	        movie.setId(rs.getInt("movie_id"));
	        movie.setName(rs.getString("name"));
	        movie.setTime(rs.getInt("time"));
	        movie.setRelease(rs.getInt("release"));
	        movie.setDirector(rs.getString("director"));
	        movie.setDescription(rs.getString("description"));
	        movie.setSeason(rs.getInt("season"));
	        movie.setEpisode(rs.getInt("episode"));
	        movie.setImage(rs.getString("image"));
	        return movie;
	    };
	}
  public List<Movie> filterMovies(String type, int minYear, int maxYear, String director) {
	    String sql = "SELECT * FROM movies WHERE release BETWEEN ? AND ?";

	    if ("film".equalsIgnoreCase(type)) {
	        sql += " AND (season IS NULL OR season = 0) AND (episode IS NULL OR episode = 0)";
	    } else if ("series".equalsIgnoreCase(type)) {
	        sql += " AND (season > 0 OR episode > 0)";
	    }

	    if (director != null && !director.isEmpty()) {
	        sql += " AND LOWER(director) = LOWER(?)";
	    }

	    return getJdbcTemplate().query(sql, preparedStatement -> {
	        preparedStatement.setInt(1, minYear);
	        preparedStatement.setInt(2, maxYear);
	        if (director != null && !director.isEmpty()) {
	            preparedStatement.setString(3, director);
	        }
	    }, movieRowMapper());
	}

  public List<String> getDirectors() {
	    String sql = "SELECT DISTINCT director FROM movies";
	    return getJdbcTemplate().queryForList(sql, String.class);
	}
  public List<Movie> filterAndSearchMovies(String keyword, String type, int minYear, int maxYear, String director, String sortBy, String sortOrder) {
	    StringBuilder sql = new StringBuilder("SELECT * FROM movies WHERE release BETWEEN ? AND ?");

	    List<Object> params = new ArrayList<>();
	    params.add(minYear);
	    params.add(maxYear);


	    if ("film".equalsIgnoreCase(type)) {
	        sql.append(" AND (season IS NULL OR season = 0) AND (episode IS NULL OR episode = 0)");
	    } else if ("series".equalsIgnoreCase(type)) {
	        sql.append(" AND (season > 0 OR episode > 0)");
	    }


	    if (director != null && !director.isEmpty()) {
	        sql.append(" AND LOWER(director) = LOWER(?)");
	        params.add(director);
	    }

	    if (keyword != null && !keyword.isEmpty()) {
	        sql.append(" AND LOWER(name) LIKE LOWER(?)");
	        params.add("%" + keyword + "%");
	    }

	    
	    sql.append(" ORDER BY ").append(sortBy).append(" ").append(sortOrder);

	    
	    return getJdbcTemplate().query(sql.toString(), params.toArray(), movieRowMapper());
	}

  
  public void insertMovie(Movie movie) {
	    String sql = "INSERT INTO movies(name, time, release, director, description, season, episode, image) VALUES (?, ?, ?, ?, ?, ?, ?,?)";
	    
	    getJdbcTemplate().update(sql, new Object[] {
	        movie.getName(), 
	        movie.getTime(), 
	        movie.getRelease(), 
	        movie.getDirector(),
	        movie.getDescription(), 
	        movie.getSeason() != 0 ? movie.getSeason() : null, // Ha 0, akkor null-t használ
	        movie.getEpisode() != 0 ? movie.getEpisode() : null,
	        movie.getImage()
	    });
	}


  public List<Movie> listMovie() {
	    String sql = "SELECT * FROM movies";
	    List<Map<String, Object>> rows = getJdbcTemplate().queryForList(sql);

	    List<Movie> result = new ArrayList<>();
	    for (Map<String, Object> row : rows) {
	        Movie movie = new Movie();

	        movie.setId((Integer) row.get("movie_id")); // movie_id nem lehet NULL
	        movie.setName((String) row.getOrDefault("name", "N/A"));
	        movie.setTime((Integer) row.getOrDefault("time", 0));
	        movie.setRelease((Integer) row.getOrDefault("release", 0));
	        movie.setDirector((String) row.getOrDefault("director", "Unknown"));
	        movie.setDescription((String) row.getOrDefault("description", "No description"));
	        movie.setImage((String) row.getOrDefault("image", "No image"));

	        // Season és Episode opcionálisak
	        if (row.get("season") != null) {
	            movie.setSeason((Integer) row.get("season"));
	        } else {
	            movie.setSeason(0); // Alapértelmezett érték
	        }
	        if (row.get("episode") != null) {
	            movie.setEpisode((Integer) row.get("episode"));
	        } else {
	            movie.setEpisode(0); // Alapértelmezett érték
	        }

	        result.add(movie);
	    }

	    return result;
	}
  public Movie getMovieById(int movie_id) {
    String sql = "SELECT * FROM movies WHERE movie_id=?";
    List<Map<String, Object>> rows = getJdbcTemplate().queryForList(sql, movie_id);

    if (rows.isEmpty()) return null;

    Map<String, Object> row = rows.get(0);
    Movie movie = new Movie();
    movie.setId((Integer) row.get("movie_id"));
    movie.setName((String) row.get("name"));
    movie.setTime((Integer) row.get("time"));
    movie.setRelease((Integer) row.get("release"));
    movie.setDirector((String) row.get("director"));
    movie.setDescription((String) row.get("description"));
	movie.setImage((String) row.get("image"));
    if (row.get("season") != null) {
      movie.setSeason((Integer) row.get("season"));
      movie.setEpisode((Integer) row.get("episode"));
    }

    return movie;
  }

  public void deleteMovie(int movieId) {
    String sql = "DELETE FROM movies WHERE movie_id ="+movieId;
    getJdbcTemplate().update(sql);
  }

  
public void deleteActorMovie(int movieId) {
    String sql = "DELETE FROM \"actor_movie\" WHERE movie_id = " + movieId;
    getJdbcTemplate().update(sql);
}

public void deleteGenreMovie(int movieId) {
    String sql = "DELETE FROM \"genre_movie\" WHERE movie_id = " + movieId;
    getJdbcTemplate().update(sql);
}

public void deleteFavorites(int movieId) {
    String sql = "DELETE FROM favorites WHERE movie_id = " + movieId;
    getJdbcTemplate().update(sql);
}

public void deleteRatings(int movieId) {
    String sql = "DELETE FROM ratings WHERE movie_id = " + movieId;
    getJdbcTemplate().update(sql);
}
public void deleteReviews(int movieId) {
    String sql = "DELETE FROM reviews WHERE movie_id = " + movieId;
    getJdbcTemplate().update(sql);
}





// In MovieDAO.java

	public void updateMovie(Movie movie) {
		String sql = "UPDATE movies SET name = ?, time = ?, release = ?, director = ?, description = ?, season = ?, episode = ?, image = ? WHERE movie_id = ?";
		getJdbcTemplate().update(sql, movie.getName(), movie.getTime(), movie.getRelease(), movie.getDirector(),
				movie.getDescription(), movie.getSeason(), movie.getEpisode(), movie.getImage(), movie.getId());
	}


}