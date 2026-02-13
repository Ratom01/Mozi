package application.controller;

import application.dao.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import application.dao.FavoriteDAO;
import application.model.User;
import application.model.Movie;
import application.model.Favorite;
import application.model.Actor;
import application.model.Genre;
import application.model.Rating;
import application.model.Review;

import java.util.List;


@Controller
public class AdminController{
    @Autowired
    private UserDAO userDAO;
    @Autowired
    private MovieDAO movieDAO;
    @Autowired
    private FavoriteDAO favoriteDAO;
    @Autowired
    private ReviewDAO reviewDAO;
    @Autowired
    private RatingDAO ratingDAO;
    @Autowired
    private ActorDAO actorDAO;
    @Autowired
    private GenreDAO genreDAO;
    

    @GetMapping("/admin")
    public String listMinden(Model model) {
        List< Movie > movieList = movieDAO.listMovie();
        List < User > userList = userDAO.listUser();
        List< Favorite > favoriteList = favoriteDAO.listFavorite();
        List < Review > reviewList = reviewDAO.listReview();
        List< Rating > ratingList = ratingDAO.listRating();
        List<Actor> actorList= actorDAO.getActors();
        List<Genre> genreList= genreDAO.listGenre();
        model.addAttribute("movies", movieList);
        model.addAttribute("users", userList);
        model.addAttribute("favorites", favoriteList);
        model.addAttribute("reviews", reviewList);
        model.addAttribute("ratings", ratingList);
        model.addAttribute("genres", genreList);
        model.addAttribute("actors", actorList);
        
        return "admin.html";
    }
    
    @PostMapping(value = "/admin/rating/delete/{movie_id}/{user_id}")
    public String deleteUser(@PathVariable("movie_id") int movie_id,@PathVariable("user_id") int user_id) {
      ratingDAO.deleteRating(movie_id, user_id);
      return "redirect:/admin";
    }
    
    @PostMapping(value = "/admin/actor/delete/{actor_id}")
    public String deleteActor(@PathVariable("actor_id") int actor_id) {
      actorDAO.deleteActorConection(actor_id);
      actorDAO.deleteActor(actor_id);
      return "redirect:/admin";
      
    }
    
    @PostMapping(value = "/admin/genre/delete/{genre_id}")
    public String deleteGenre(@PathVariable("genre_id") int genre_id) {
      genreDAO.deleteGenreConection(genre_id);
      genreDAO.deleteGenre(genre_id);
      return "redirect:/admin";
    }
    
    @GetMapping("admin/genre/addgenre")
    public String addGenreView() {
      return "genre-add";
    }
    
    @PostMapping(value = "/admin/genre/create")
    public String CreateGenre(@RequestParam("name") String name) {
      Genre genre = new Genre(name);
      genreDAO.insertGenre(genre);
      return "redirect:/admin";
    }
    
    
    @GetMapping("/admin/rating/edit/{movie_id}/{user_id}")
    public String editRating(@PathVariable("movie_id") int movie_id, @PathVariable("user_id") int user_id, Model model) {
      Rating  rating=ratingDAO.getRatingByMovieIdAndUserId(movie_id, user_id);
      if (rating == null) {
      }
      model.addAttribute("rating", rating);
      return "rating-edit";
    }


    @PostMapping("/admin/rating/update/{movie_id}/{user_id}")
    public String updateRating(@PathVariable("movie_id") int movie_id, @PathVariable("user_id") int user_id, @RequestParam("rating") int rating) {
      ratingDAO.updateRating(user_id, movie_id, rating);
      return "redirect:/admin";  // Vagy a megfelelő oldal, ahová vissza szeretnél navigálni
    }
    
    
    @PostMapping("/admin/favorite/delete/{user_id}/{movie_id}")
    public String removeFavorite(@PathVariable("movie_id") int movieId, 
                                 @PathVariable("user_id") int userId) {
 
        favoriteDAO.removeFavorite(userId, movieId);
        return "redirect:/admin";
    }

    @GetMapping("admin/genre/edit/{id}")
    public String editGenre(@PathVariable("id") int genreId, Model model) {
        Genre genre = genreDAO.getGenreById(genreId);
        List<Movie> allMovies = genreDAO.getAllMovies();
        List<Integer> assignedMovies = genreDAO.getAssignedMoviesForGenre(genreId);

        model.addAttribute("genre", genre);
        model.addAttribute("allMovies", allMovies);
        model.addAttribute("assignedMovies", assignedMovies);
        return "genre-edit";
    }

    // POST: Műfaj frissítése
    @PostMapping("admin/genre/update")
    public String updateGenre(
        @RequestParam("genreId") int genreId,
        @RequestParam("name") String name,
        @RequestParam(value = "movies", required = false) List<Integer> movieIds) {

        genreDAO.updateGenreName(genreId, name);
        genreDAO.updateGenreMovies(genreId, movieIds != null ? movieIds : List.of());
        return "redirect:/admin";
    }
    
    

}