package Lec15_Design_BookMyShow.service;

import Lec15_Design_BookMyShow.entities.Movie;
import Lec15_Design_BookMyShow.entities.Screen;
import Lec15_Design_BookMyShow.entities.Show;
import Lec15_Design_BookMyShow.entities.Theater;
import Lec15_Design_BookMyShow.enums.City;

import java.time.LocalDate;
import java.util.*;

public class TheaterService {
    private final Map<City, List<Theater>> cityTheaters=new HashMap<>();

    public void addTheater(Theater theater){
        cityTheaters.computeIfAbsent(theater.getCity(), c->new ArrayList<>()).add(theater);
    }

    public Set<Movie> getMovie(City city, LocalDate date){
        Set<Movie> movies=new HashSet<>();
        List<Theater> theaters=cityTheaters.getOrDefault(city,List.of());

        for(Theater theater:theaters){
            for (Screen screens:theater.getScreens()){
                for (Show show:screens.getShows(date)){
                    movies.add(show.getMovie());
                }
            }
        }
        return movies;
    }

    public List<Theater> getTheater(City city, Movie movie, LocalDate date){

        List<Theater> theaters= cityTheaters.getOrDefault(city,List.of());
        return theaters.stream()
                .filter(
                        t->t.getScreens()
                                .stream()
                                .anyMatch(
                                        s->s.getShows(date)
                                                .stream()
                                                .anyMatch(
                                                        show -> show.getMovie()
                                                                .equals(movie)
                                                )
                                )
                ).toList();
    }

   public List<Show> getShows(Movie movie, LocalDate date, Theater theater){
        List<Show>showsList=new ArrayList<>();

        for (Screen screens:theater.getScreens()){
            for(Show show:screens.getShows(date)){
                if(show.getMovie().equals(movie)){
                    showsList.add(show);
                }
            }
        }
        return showsList;
    }



}














