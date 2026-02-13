package application.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.sql.DataSource;

import application.model.Movie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.support.JdbcDaoSupport;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;
import application.model.User;

@Repository
public class UserDAO extends JdbcDaoSupport {

  @Autowired
  BCryptPasswordEncoder passwordEncoder;

  @Autowired
  DataSource dataSource;

  @PostConstruct
  private void initialize() {
    setDataSource(dataSource);
  }

  public void insertUser(User user) {
    String sql = "INSERT INTO users(email, username, password, role) VALUES (?, ?, ?, ?)";
    getJdbcTemplate().update(sql, new Object[] {
      user.getEmail(), user.getUserName(), passwordEncoder.encode(user.getPassword()), user.getRole()
    });
  }

  public List <User> listUser() {
    String sql = "SELECT * FROM users";
    List < Map < String, Object >> rows = getJdbcTemplate().queryForList(sql);

    List < User > result = new ArrayList < User > ();
    for (Map < String, Object > row: rows) {
      User user = new User();
      user.setId((Integer) row.get("user_id"));
      user.setUserName((String) row.get("username"));
      user.setPassword((String) row.get("password"));
      user.setEmail((String) row.get("email"));
      user.setRole((String) row.get("role"));
      result.add(user);
    }

    return result;
  }

  public User getUserById(int id) {
    String sql = "SELECT * FROM users WHERE user_id=?";
    List < Map < String, Object >> rows = getJdbcTemplate().queryForList(sql, id);

    List < User > result = new ArrayList < User > ();
    for (Map < String, Object > row: rows) {
      User user = new User();
      user.setId((Integer) row.get("user_id"));
      user.setEmail((String) row.get("email"));
      user.setUserName((String) row.get("username"));
      user.setPassword((String) row.get("password"));
      user.setRole((String) row.get("role"));
      result.add(user);
    }

    return result.get(0);
  }

  public User getUserByEmail(String email) {
    String sql = "SELECT * FROM users WHERE email=?";
    List < Map < String, Object >> rows = getJdbcTemplate().queryForList(sql, email);

    List < User > result = new ArrayList < User > ();
    for (Map < String, Object > row: rows) {
      User user = new User();
      user.setId((Integer) row.get("user_id"));
      user.setEmail((String) row.get("email"));
      user.setUserName((String) row.get("username"));
      user.setPassword((String) row.get("password"));
      user.setRole((String) row.get("role"));
      result.add(user);
    }

    if (result.isEmpty()) {
      return null;
    }

    return result.get(0);
  }

  public void updateUser(User user) {
    String sql = "UPDATE users SET username=?, email=?, password=?,role=? WHERE user_id=?";
    getJdbcTemplate().update(sql, user.getUserName(), user.getEmail(), user.getPassword(), user.getRole(),user.getId() );
  }

  public boolean existsByUsername(String username, int userId) {
	    String sql = "SELECT COUNT(*) FROM users WHERE username = ? AND user_id != ?";
	    Integer count = getJdbcTemplate().queryForObject(sql, new Object[] { username, userId }, Integer.class);
	    return count != null && count > 0;
	}

	public boolean existsByEmail(String email, int userId) {
	    String sql = "SELECT COUNT(*) FROM users WHERE email = ? AND user_id != ?";
	    Integer count = getJdbcTemplate().queryForObject(sql, new Object[] { email, userId }, Integer.class);
	    return count != null && count > 0;
	}

    public boolean isUsernameTaken(String username) {
        String sql = "SELECT COUNT(*) FROM users WHERE username = ?";

        int count = getJdbcTemplate().queryForObject(sql, new Object[]{username}, Integer.class);

        return count > 0;
    }
	
	
	public void deleteFavoritesUser(int userId) {
	    String sql = "DELETE FROM favorites WHERE user_id = " + userId;
	    getJdbcTemplate().update(sql);
	}
	public void deleteUser(int userId) {
	    String sql = "DELETE FROM users WHERE user_id = " + userId;
	    getJdbcTemplate().update(sql);
	}
	public void deleteRatingsUser(int userId) {
	    String sql = "DELETE FROM ratings WHERE user_id = " + userId;
	    getJdbcTemplate().update(sql);
	}
	public void deleteReviewsUser(int userId) {
	    String sql = "DELETE FROM reviews WHERE user_id = " + userId;
	    getJdbcTemplate().update(sql);
	}

}

