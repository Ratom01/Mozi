package application.controller;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import application.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import application.dao.UserDAO;
import application.dao.FavoriteDAO;
import application.dao.MovieDAO;
import application.dao.ReviewDAO;
import application.dao.RatingDAO;
import application.dao.GenreDAO;
import application.dao.ActorDAO;

@Controller
public class MovieController {

  @Autowired
  private MovieDAO movieDAO;

  @Autowired
  private UserDAO userDAO;

  @Autowired
  private ReviewDAO reviewDAO;

  @Autowired
  private RatingDAO ratingDAO;
 
  @Autowired
  private FavoriteDAO favoriteDAO;

  @Autowired
  private GenreDAO genreDAO;

  @Autowired ActorDAO actorDAO;
  
  
  /*
  	Főoldalhoz tartoző view, kilistázz pár top listát genre alapján és népszerűségi listát
  */

  
  /*
	A filmek kezeléséhez tartozó oldal
  */
  @GetMapping(value = "/handlemovies") 
  public String movieHandleView() { 
	  //TODO
	  
	  return "moviehandle";
  }
  
  /*
	A film törléshez tartozó post metódus
  */
  @PostMapping(value = "admin/movie/delete/{movie_id}")
  public String deleteMovie(@PathVariable("movie_id") int movie_id) {
    movieDAO.deleteActorMovie(movie_id);
    movieDAO.deleteGenreMovie(movie_id);
    movieDAO.deleteFavorites(movie_id);
    movieDAO.deleteRatings(movie_id);
    movieDAO.deleteReviews(movie_id);
    movieDAO.deleteMovie(movie_id);
    return "redirect:/admin";
  }


  @GetMapping("admin/movie/addmovie")
  public String addMovieView() {
    return "movie-add";
  }


  /*
	Az új film létrehozásához tartozó post metódus
  */
  @PostMapping(value = "/admin/movie/createmovie")
  public String createMovie(
          @RequestParam("name") String name,
          @RequestParam("time") int time,
          @RequestParam("release") int release,
          @RequestParam("director") String director,
          @RequestParam("description") String description,
          @RequestParam(value = "season", required = false) Integer season,
          @RequestParam(value = "episode", required = false) Integer episode) {

    Movie newMovie = new Movie(name, time, release, director, description);
    if (season != null && episode != null) {
      newMovie.setSeason(season);
      newMovie.setEpisode(episode);
    }
    String image="https://motivatevalmorgan.com/wp-content/uploads/2016/06/default-movie.jpg";
    newMovie.setImage(image);
    movieDAO.insertMovie(newMovie);
    return "redirect:/admin";
  }



  /*
	A film updatehez tartozó post metódus
  */


  @GetMapping("/admin/movie/edit/{id}")
  public String editMovie(@PathVariable("id") int movie_id, Model model) {
    Movie movie = movieDAO.getMovieById(movie_id);
    if (movie == null) {
      return "redirect:/admin";  // Ha nem található a film, átirányítás
    }
    model.addAttribute("movie", movie);
    return "movie-edit";  // Az edit nézet visszaadása
  }


  // Update movie 
  @PostMapping("admin/movie/update/{id}")
  public String updateMovie(@PathVariable("id") int movie_id,
                            @RequestParam("name") String name,
                            @RequestParam("time") int time,
                            @RequestParam("release") int release,
                            @RequestParam("director") String director,
                            @RequestParam("description") String description,
                            @RequestParam(value = "season", required = false) Integer season,
                            @RequestParam(value = "episode", required = false) Integer episode,
                            @RequestParam("image") String image) {
      Movie movie = new Movie(name, time, release, director, description);
      movie.setId(movie_id);
      if (season != null && episode != null) {
          movie.setSeason(season);
          movie.setEpisode(episode);
      }
   // Ha az image mező üres vagy null, alapértelmezett értéket állítunk be
      if (image == null || image.trim().isEmpty()|| !isValidImageFormat(image)) {
          image = "https://motivatevalmorgan.com/wp-content/uploads/2016/06/default-movie.jpg";
      }
      movie.setImage(image);
      movieDAO.updateMovie(movie);
      return "redirect:/admin";
  }
	//Képformátum ellenőrzése
	private boolean isValidImageFormat(String image) {
	   String lowerCaseImage = image.toLowerCase();
	   return lowerCaseImage.endsWith(".jpg") || 
	          lowerCaseImage.endsWith(".jpeg") || 
	          lowerCaseImage.endsWith(".png") || 
	          lowerCaseImage.endsWith(".gif") || 
	          lowerCaseImage.endsWith(".bmp");
	}



  @GetMapping("/movie")
  public String getMovies(
          @RequestParam(value = "keyword", required = false) String keyword,
          @RequestParam(value = "type", required = false) String type,
          @RequestParam(value = "minYear", required = false, defaultValue = "1900") int minYear,
          @RequestParam(value = "maxYear", required = false, defaultValue = "2024") int maxYear,
          @RequestParam(value = "director", required = false) String director,
          @RequestParam(value = "sortBy", required = false, defaultValue = "movie_id") String sortBy,
          @RequestParam(value = "sortOrder", required = false, defaultValue = "asc") String sortOrder,
          Model model) {

      List<Movie> movies = movieDAO.filterAndSearchMovies(keyword, type, minYear, maxYear, director, sortBy, sortOrder);
      
      for (Movie movie : movies) {
    	  String imagePath = movie.getImage();


    	    movie.setImage(imagePath);

          // Átlagos értékelés hozzárendelése
          double averageRating = ratingDAO.getAverageRatingByMovieId(movie.getId());
          movie.setRating(averageRating); // Filmhez hozzárendeljük az átlagos értékelést
      }

      List<String> directors = movieDAO.getDirectors();

      model.addAttribute("movies", movies);
      model.addAttribute("directors", directors);
      model.addAttribute("keyword", keyword);
      model.addAttribute("type", type);
      model.addAttribute("minYear", minYear);
      model.addAttribute("maxYear", maxYear);
      model.addAttribute("director", director);
      model.addAttribute("sortBy", sortBy);
      model.addAttribute("sortOrder", sortOrder);
      
      return "movie";
  }
  @GetMapping("/movie/{id}")  // A path paraméterre hivatkozunk
  public String showMovieDetails(@PathVariable("id") int movieId, Model model) {
      // Lekérdezzük az aktuális hitelesítési információkat
      Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
      
      // Lekérdezzük a filmet az ID alapján
      Movie movie = movieDAO.getMovieById(movieId);
      model.addAttribute("movie", movie);

      // Lekérdezzük a filmhez tartozó véleményeket
      List<Review> reviews = reviewDAO.getReviewByMovieId(movieId);
      model.addAttribute("reviews", reviews);

      // Lekérdezzük a filmhez tartozó műfajokat
      List<Genre> genres = genreDAO.getGenreByMovie(movieId);
      model.addAttribute("genres", genres);

      // Lekérdezzük a filmhez tartozó színészeket
      List<Actor> actors = actorDAO.getActorByMovie(movieId);
      model.addAttribute("actors", actors);

      // Átlagos értékelés kiszámítása
      double averageRating = ratingDAO.getAverageRatingByMovieId(movieId);
      model.addAttribute("averageRating", averageRating);
      
      Integer userRating = null;
      
      // Ellenőrizzük, hogy a felhasználó be van-e jelentkezve
      boolean favoriteExists = false;
      boolean reviewExists = false;
      if (authentication != null && authentication.isAuthenticated() && !"anonymousUser".equals(authentication.getPrincipal())) {
          // Bejelentkezett felhasználó adatainak lekérdezése
          User user = (User) authentication.getPrincipal();  // A `User` osztályból nyerjük ki
          int userId = user.getId();

          // Ellenőrizzük, hogy a film a felhasználó kedvencei között szerepel-e
          favoriteExists = favoriteDAO.isFavorite(userId, movieId); // Feltételezzük, hogy ez a metódus lekérdezi a kedvenc állapotot
          reviewExists = reviewDAO.isReview(userId, movieId);
          
          userRating = ratingDAO.getRatingByUserAndMovie(userId, movieId);
      }

      // A kedvenc státusz átadása a modellnek
      model.addAttribute("favoriteExists", favoriteExists);
      model.addAttribute("reviewExists", reviewExists);
      model.addAttribute("userRating", userRating);

      return "movie-details";  // A movie-details.html nézetet fogjuk visszaadni
  }

  
  private User getCurrentUser() {
	    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
	    if (authentication == null || !authentication.isAuthenticated()) {
	      return null;
	    }

	    String currentEmail = authentication.getName();
	    return userDAO.getUserByEmail(currentEmail);
	  }

  
  @PostMapping("/profile/rating/add")
  public String addOrUpdateRating(@RequestParam("movieId") int movieId, @RequestParam("rating") int rating) {
      Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
      User user = (User) authentication.getPrincipal();
      int userId = user.getId();

      // Ellenőrizzük, hogy a felhasználó adott-e már értékelést, és ennek megfelelően frissítünk vagy hozzáadunk
      Integer existingRating = ratingDAO.getRatingByUserAndMovie(userId, movieId);
      if (existingRating != null) {
          ratingDAO.updateRating(userId, movieId, rating);
      } else {
          ratingDAO.addRating(userId, movieId, rating);
      }

      return "redirect:/movie/" + movieId;
  }
  
  // Vélemény törlése és módosítása metódusok

  
  @GetMapping("/admin/review/edit/{movie_id}/{user_id}")
  public String editReview(@PathVariable("movie_id") int movie_id, @PathVariable("user_id") int user_id, Model model) {
    Review review = reviewDAO.getReviewByMovieIdAndUserId(movie_id, user_id);
    if (review == null) {
    }
    model.addAttribute("review", review);
    return "review-edit";
  }

  @PostMapping("/admin/review/delete/{movie_id}/{user_id}")
  public String deleteReview(@PathVariable("movie_id") int movieId, @PathVariable("user_id") int userId) {
    reviewDAO.deleteReview(movieId, userId);
    return "redirect:/admin";
  }

  @PostMapping("/admin/review/update/{movie_id}/{user_id}")
  public String updateReview(@PathVariable("movie_id") int movie_id, @PathVariable("user_id") int user_id, @RequestParam("description") String description) {
    reviewDAO.updateReview(movie_id, user_id, description);
    return "redirect:/admin";  // Vagy a megfelelő oldal, ahová vissza szeretnél navigálni
  }

  @PostMapping("/movie/review/add/{movie_id}")  // A path paraméterre hivatkozunk
  public String createMovieReview(@PathVariable("movie_id") int movie_id, @RequestParam("description") String description) {
      Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
      User user = (User) authentication.getPrincipal();
      int user_id = user.getId();
      reviewDAO.createReview(user_id, movie_id, description);
      return "redirect:/movie/{movie_id}";
  }
    @PostMapping("/movie/review/edit/{movie_id}")  // A path paraméterre hivatkozunk
    public String updateMovieReview(@PathVariable("movie_id") int movie_id, @RequestParam("update-description") String description) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        int user_id = user.getId();
        reviewDAO.updateReview(movie_id, user_id, description);
        return "redirect:/movie/{movie_id}";
    }
  @GetMapping("/")
  public String showMovies(@RequestParam(value = "genre", required = false) String genre, Model model) {
      // Műfajok lekérdezése
      List<String> genres = movieDAO.getAllGenres();
      model.addAttribute("genres", genres);

      // Filmek lekérdezése
      List<Movie> movies = genre != null && !genre.isEmpty() 
                           ? movieDAO.getTopMoviesByGenre(genre) 
                           : movieDAO.listMovie();

      // Képek és értékelések hozzárendelése
      for (Movie movie : movies) {
    	  String imagePath = movie.getImage();
    	  movie.setImage(imagePath);

          // Átlagos értékelés hozzárendelése
          double averageRating = ratingDAO.getAverageRatingByMovieId(movie.getId());
          movie.setRating(averageRating); // Filmhez hozzárendeljük az átlagos értékelést
      }
      movies.sort((m1, m2) -> Double.compare(m2.getRating(), m1.getRating()));

      // Model attribútumok átadása
      model.addAttribute("movies", movies);
      model.addAttribute("selectedGenre", genre);

      return "index"; // Thymeleaf sablon neve
  }

}