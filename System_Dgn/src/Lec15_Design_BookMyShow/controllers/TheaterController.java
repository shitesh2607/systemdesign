package Lec15_Design_BookMyShow.controllers;

import Lec15_Design_BookMyShow.entities.Movie;
import Lec15_Design_BookMyShow.entities.Show;
import Lec15_Design_BookMyShow.entities.Theater;
import Lec15_Design_BookMyShow.enums.City;
import Lec15_Design_BookMyShow.service.TheaterService;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public class TheaterController {

    private final TheaterService theaterService;

    public TheaterController(){
        this.theaterService=new TheaterService();
    }

    public void addTheater(Theater Theater) {
        theaterService.addTheater(Theater);
    }

    public Set<Movie> getMovies(City city, LocalDate date) {
        return theaterService.getMovie(city, date);
    }

    public List<Theater> getTheaters(City city, Movie movie, LocalDate date) {
        return theaterService.getTheater(city, movie, date);
    }

    public List<Show> getShows(Movie movie, LocalDate date, Theater Theater) {
        return theaterService.getShows(movie, date, Theater);
    }


}
