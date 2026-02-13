package application.controller;

import application.dao.*;
import application.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@Controller
public class UserController {

  @Autowired
  private UserDAO userDAO;
  @Autowired
  private ReviewDAO reviewDAO;
  @Autowired
  private MovieDAO movieDAO;
  @Autowired
  private FavoriteDAO favoriteDAO;
  @Autowired
  private PasswordEncoder passwordEncoder;
  @Autowired
  private RatingDAO ratingDAO;

  @GetMapping("/register")
  public String register() {
    return "register";
  }

  @GetMapping("/loginuser")
  public String login() {
    return "login";
  }

  @PostMapping(value = "/registeruser")
  public String registerUser(@RequestParam("email") String email, @RequestParam("username") String username, @RequestParam("password") String password, @RequestParam("role") String role, Model model) {

    if (userDAO.isUsernameTaken(username)) {
      model.addAttribute("error", "Ez a felhasználónév már foglalt.");
      return "register";
    }

    User user = new User(email, username, password, role);
    userDAO.insertUser(user);
    return "redirect:/";
  }

  @GetMapping(value = "/profile")
  public String indexView(Model model) {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    String email = authentication.getName();
    User loginedUser = userDAO.getUserByEmail(email);
    model.addAttribute("users", loginedUser);

    List<Review> reviews = reviewDAO.getReviewByID(loginedUser.getId());
    model.addAttribute("reviews", reviews);

    List<Movie> movies = movieDAO.listMovie();



    List<Favorite> favorites = favoriteDAO.listFavorite();
    List<Movie> favoriteMovies = new ArrayList<>();


    for (Favorite favorite : favorites) {
      if (favorite.getUser_id() == loginedUser.getId()) {
        for (Movie movie : movies) {
          if (movie.getId() == favorite.getMovie_id()) {
            favoriteMovies.add(movie);
          }
        }
      }
    }

    model.addAttribute("favoriteMovies", favoriteMovies);

    List<Rating> ratings = ratingDAO.listRating();
    List<Map<String, Object>> ratingsWithMovieNames = new ArrayList<>();
    for (Rating rating : ratings) {
      if (rating.getUser_id() == loginedUser.getId()) {
        for (Movie movie : movies) {
          if (movie.getId() == rating.getMovie_id()) {
            Map<String, Object> ratingWithMovieName = new HashMap<>();
            ratingWithMovieName.put("rating", rating);
            ratingWithMovieName.put("movieName", movie.getName());
            ratingsWithMovieNames.add(ratingWithMovieName);
            break;
          }
        }
      }
    }
    model.addAttribute("ratings", ratingsWithMovieNames);



    for (Review review : reviews) {
      for (Movie movie : movies) {
        if (movie.getId() == review.getMovie_id()) {
          review.setMovieName(movie.getName());
          break;
        }
      }
    }

    return "profile";
  }
  
  
  
  /*
  @PostMapping(value = "/loginuser")
    public String loginUser(@RequestParam("email") String email, @RequestParam("password") String password, Model model)
    {
      User user = userDAO.getUserByEmail(email);

      if (user == null || !passwordEncoder.matches(password, user.getPassword())) {
          model.addAttribute("fail", "Hibás felhasználónév vagy jelszó");
          return "/register";
      }

      model.addAttribute("success", "Sikeres bejelentkezés!");

      // Itt történik meg a bejelentkezés (session kezelés, stb.)
      //session.setAttribute("loggedInUser", user);
      return "redirect:/";
    }
    */
  @GetMapping("/admin/user/edit/{id}")
  public String editUser(@PathVariable("id") int user_id, Model model) {
    User user=userDAO.getUserById(user_id);
    if (user == null) {
      return "redirect:/admin";  
    }
    model.addAttribute("user", user);
    return "user-edit"; 
  }
  
  @GetMapping("admin/user/adduser")
  public String addUserView() {
    return "user-add";
  }

  
  @PostMapping(value = "/admin/user/create")
  public String CreateUser(@RequestParam("email") String email, @RequestParam("username") String username, @RequestParam("password") String password, @RequestParam("role") String role) {
    User user = new User(email, username, password, role);
    userDAO.insertUser(user);
    return "redirect:/admin";
  }
  
  @PostMapping("admin/user/update/{id}")
  public String updateUser(@PathVariable("id") int userId,
                           @RequestParam("name") String userName,
                           @RequestParam("mail") String email,
                           @RequestParam("password") String password,
                           @RequestParam("role") String role,
                           Model model) {
      
     
      
      // Meglévő felhasználói adatok lekérdezése az adatbázisból
      User user = new User();
      // Frissítendő mezők beállítása
      user.setEmail(email);

      user.setRole(role);
      user.setUserName(userName);
      user.setId(userId);
      User seged=userDAO.getUserById(userId);
      // Jelszó frissítése csak akkor, ha új jelszót adtak meg
      if (!password.isEmpty() && password!=seged.getPassword()) {
          user.setPassword(passwordEncoder.encode(password));
      }
      else {
          user.setPassword(password);
      }
      // Felhasználói adatok frissítése az adatbázisban
      userDAO.updateUser(user);
      
      return "redirect:/admin"; // Vissza az admin oldalra a frissítés után
  }
  @PostMapping(value = "/admin/user/delete/{user_id}")
  public String deleteUser(@PathVariable("user_id") int user_id) {
    userDAO.deleteUser(user_id);
	userDAO.deleteFavoritesUser(user_id);
    userDAO.deleteRatingsUser(user_id);
    userDAO.deleteReviewsUser(user_id);;
    return "redirect:/admin";
  }



  @GetMapping("/logout")
  public String logout(HttpServletRequest request, HttpServletResponse response,
                       @RequestParam(value = "redirect", required = false) String redirect) {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

    if (authentication != null) {
      SecurityContextHolder.clearContext();
    }
    return "redirect:/";
  }

  //usename módosítás
  @PostMapping("/updateUsername")
  public String updateUsername(@RequestParam("username") String username, Model model) {
    User user = getCurrentUser();
    user.setUserName(username);
    userDAO.updateUser(user);
    return "redirect:/profile";
  }

  //email módosítás
  @PostMapping("/updateEmail")
  public String updateEmail(@RequestParam("email") String email, Model model, HttpSession session) {
    User user = getCurrentUser();
    user.setEmail(email);
    userDAO.updateUser(user);
    Authentication authentication = new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword(), user.getAuthorities());
    SecurityContextHolder.getContext().setAuthentication(authentication);
    return "redirect:/profile";
  }

  //jelszó módosítás
  @PostMapping("/updatePassword")
  public String updatePassword(@RequestParam("password") String password, Model model, HttpSession session) {
    String encodedPassword = passwordEncoder.encode(password);
    User user = getCurrentUser();
    user.setPassword(encodedPassword);
    userDAO.updateUser(user);

    Authentication authentication = new UsernamePasswordAuthenticationToken(
            user.getEmail(), encodedPassword, user.getAuthorities());
    SecurityContextHolder.getContext().setAuthentication(authentication);

    session.setAttribute("SPRING_SECURITY_CONTEXT", SecurityContextHolder.getContext());

    return "redirect:/profile";
  }


  private User getCurrentUser() {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    if (authentication == null || !authentication.isAuthenticated()) {
      return null;
    }

    String currentEmail = authentication.getName();
    return userDAO.getUserByEmail(currentEmail);
  }
  
  @PostMapping("/profile/favorite/add")
  public String addFavorite(@RequestParam("movieId") int movieId) {
      // Bejelentkezett felhasználó lekérdezése
      Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
      User user = (User) authentication.getPrincipal();
      
      // A kedvenc hozzáadása a kedvencek táblához
      favoriteDAO.addFavorite(user.getId(), movieId);
      
      // Visszairányít a film oldalára
      return "redirect:/movie/" + movieId;
  }


  @PostMapping("/profile/favorite/remove")
  public String removeFavorite(@RequestParam("movieId") int movieId, @RequestParam(value = "redirectUrl", required = false) String redirectUrl) {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    User user = (User) authentication.getPrincipal();

    // A kedvenc törlése a kedvencek táblából
    favoriteDAO.removeFavorite(user.getId(), movieId);

    // Ha van megadott visszairányítási URL, akkor oda irányítunk vissza
    if (redirectUrl != null && !redirectUrl.trim().isEmpty()) {
      return "redirect:" + redirectUrl;
    }

    // Alapértelmezett visszairányítás
    return "redirect:/";
  }
  
  
  @PostMapping("/profile/favorite/removes")
  public String removeFavorites(@RequestParam("movieId") int movieId, @RequestParam(value = "redirectUrl", required = false) String redirectUrl) {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    User user = (User) authentication.getPrincipal();

    // A kedvenc törlése a kedvencek táblából
    favoriteDAO.removeFavorite(user.getId(), movieId);

    // Ha van megadott visszairányítási URL, akkor oda irányítunk vissza
    if (redirectUrl != null && !redirectUrl.trim().isEmpty()) {
      return "redirect:" + redirectUrl;
    }

    // Alapértelmezett visszairányítás
    return "redirect:/profile";
  }

  @PostMapping("/profile/review/delete/")
  public String deleteReview(@RequestParam("movieId") int movieId) {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    User user = (User) authentication.getPrincipal();

    reviewDAO.deleteReview(movieId, user.getId());
    return "redirect:/profile";
  }

  @PostMapping("/profile/rating/delete")
  public String deleteRatings(@RequestParam("movieId") int movieId) {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    User user = (User) authentication.getPrincipal();

    ratingDAO.deleteRating(movieId, user.getId());
    return "redirect:/profile";
  }
  @GetMapping("/profile/rating/edit/{movieId}/{userId}")
  public String editRating(
          @PathVariable("movieId") int movieId,
          @PathVariable("userId") int userId,
          Model model
  ) {
    // Lekérdezi az aktuális értékelést az adatbázisból
    Rating rating = ratingDAO.getRatingByMovieIdAndUserId(movieId, userId);

    // Ha nincs ilyen értékelés, visszairányít a profil oldalra
    if (rating == null) {
      return "redirect:/profile";
    }

    // Hozzáadja a modellt az oldalhoz
    model.addAttribute("rating", rating);
    model.addAttribute("movieId", movieId);
    model.addAttribute("userId", userId);

    // Az oldal neve, például edit_rating.html
    return "edit_rating_user";
  }

  
  @PostMapping("/profile/rating/update/{movie_id}/{user_id}")
  public String updateRating(@PathVariable("movie_id") int movie_id, @PathVariable("user_id") int user_id, @RequestParam("rating") int rating) {
    ratingDAO.updateRating(user_id, movie_id, rating);
    return "redirect:/profile";
  }
  @GetMapping("/profile/review/edit/{movieId}/{userId}")
  public String editReview(
          @PathVariable("movieId") int movieId,
          @PathVariable("userId") int userId,
          Model model
  ) {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    User user = (User) authentication.getPrincipal();

    if (user.getId() != userId) {
      return "redirect:/profile";
    }

    Review review = reviewDAO.getReviewByMovieIdAndUserId(movieId, userId);

    if (review == null) {
      return "redirect:/profile";
    }

    model.addAttribute("review", review);

    return "edit_review_user";
  }
  @PostMapping("/profile/review/update")
  public String updateReview(
          @RequestParam("movieId") int movieId,
          @RequestParam("userId") int userId,
          @RequestParam("description") String description
  ) {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    User currentUser = (User) authentication.getPrincipal();

    if (currentUser.getId() != userId) {
      return "redirect:/profile?error=unauthorized";
    }
    reviewDAO.updateReview(movieId, userId, description);

    return "redirect:/profile";
  }


}

