package application.controller;

import application.dao.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import application.model.User;
import application.model.Movie;
import application.model.Favorite;
import application.model.Rating;
import application.model.Review;
import application.model.Actor;

import java.util.List;


@Controller
public class ActorController{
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

    @GetMapping("/actor")
    public String listActors(Model model) {
        List<Actor> actorList = actorDAO.getActorsWithMovies();
        model.addAttribute("actor", actorList);
        return "actor";
    }
    @GetMapping("admin/actor/addactor")
    public String addUserView() {
      return "actor-add";
    }
    @PostMapping(value = "/admin/actor/create")
    public String CreateActor(@RequestParam("name") String name) {
      Actor actor = new Actor(name);
      actorDAO.insertActor(actor);
      return "redirect:/admin";
    }
    
    @GetMapping("/admin/actor/edit/{id}")
    public String editActor(@PathVariable("id") int actorId, Model model) {
        Actor actor = actorDAO.getActorById(actorId); 
        List<Movie> allMovies = actorDAO.getAllMovies(); 
        List<Integer> assignedMovies = actorDAO.getAssignedMovies(actorId); 

        model.addAttribute("actor", actor);
        model.addAttribute("allMovies", allMovies);
        model.addAttribute("assignedMovies", assignedMovies);
        return "actor-edit";
    }

    // Update movie 
    @PostMapping("/admin/actor/update")
    public String updateActor(
        @RequestParam("actorId") int actorId,
        @RequestParam("name") String name,
        @RequestParam(value = "movies", required = false) List<Integer> movieIds) {

        actorDAO.updateActorName(actorId, name); // Színész neve frissítése
        actorDAO.updateActorMovies(actorId, movieIds != null ? movieIds : List.of()); // Hozzárendelések frissítése

        return "redirect:/admin";
    }
}