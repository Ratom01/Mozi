package application.model;

import java.io.Serializable;

public class Movie implements Serializable {

  private static final long serialVersionUID = 1L;

  int id;
  String name;
  int time;
  int release;
  String director;
  String description;
  int season ;
  int episode ;
  String image;
  double rating;
  
  public Movie() {}

  public Movie(String name, int time, int release, String director, String description) {
    this.name = name;
    this.time = time;
    this.release = release;
    this.director = director;
    this.description = description;
  }
  public Movie(String name, int time) {
    this.name = name;
    this.time = time;
  }
  
  public Movie(int id, String name) {
	    this.name = name;
	    this.id = id;
	  }
  
  public Movie(String name, int time, int release, String director, String description, int season, int episode) {
	this.name = name;
	this.time = time;
	this.release = release;
	this.director = director;
	this.description = description;
	this.season = season;
	this.episode = episode;
  }
  public Movie(int id, String name, int time, int release, String director, String description, int season, int episode) {
    this.id = id;
    this.name = name;
    this.time = time;
    this.release = release;
    this.director = director;
    this.description = description;
    this.season = season;
    this.episode = episode;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }
  
  public double getRating() {
	  return rating;
  }
  
  public void setRating(double rating) {
	  this.rating = rating;
  }

  public int getTime() {
    return time;
  }

  public void setTime(int time) {
    this.time = time;
  }

  public int getRelease() {
    return release;
  }

  public void setRelease(int release) {
    this.release = release;
  }

  public String getDirector() {
    return director;
  }

  public void setDirector(String director) {
    this.director = director;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public int getSeason() {
    return season;
  }

  public void setSeason(int season) {
    this.season = season;
  }

  public int getEpisode() {
    return episode;
  }

  public void setEpisode(int episode) {
    this.episode = episode;
  }

  public String getImage() {
    return image;
  }

  public void setImage(String image) {
    this.image = image;
  }

  @Override
  public String toString() {
    return "Movie [name=" + name + ", time=" + time + ", release=" + release + "]";
  }

}