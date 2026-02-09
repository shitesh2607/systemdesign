package Lec15_Design_BookMyShow.entities;

public class Movie {
    public final String movieName;
    //public final int duration;

    public Movie(String movieName){
        this.movieName=movieName;
    }

    public String getName() {
        return movieName;
    }
}
