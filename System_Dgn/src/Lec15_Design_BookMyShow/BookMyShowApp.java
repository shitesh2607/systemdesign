package Lec15_Design_BookMyShow;

import Lec15_Design_BookMyShow.controllers.BookingController;
import Lec15_Design_BookMyShow.controllers.TheaterController;
import Lec15_Design_BookMyShow.entities.*;
import Lec15_Design_BookMyShow.enums.City;
import Lec15_Design_BookMyShow.enums.SeatCategory;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class BookMyShowApp {

    private TheaterController TheaterController;
    private BookingController bookingController;

    public static void main(String[] args) {

        BookMyShowApp app = new BookMyShowApp();

        app.initialize();
        app.userFlow();
    }

    private void initialize() {

        TheaterController = new TheaterController();
        bookingController = new BookingController();

        /*
         * 1. Create Movies
         */
        Movie baahubali = new Movie("BAAHUBALI");
        Movie avengers = new Movie("AVENGERS");

        /*
         * 2. Create Theater -> Screen -> Seats
         */
        Screen inoxScreen1 = new Screen(1, createSeats());

        Theater inoxTheaterBangalore = new Theater(
                "INOX",
                City.BANGALORE,
                List.of(inoxScreen1)
        );

        Screen pvrScreen1 = new Screen(1, createSeats());

        Theater pvrTheaterDelhi = new Theater(
                "PVR",
                City.DELHI,
                List.of(pvrScreen1)
        );

        TheaterController.addTheater(inoxTheaterBangalore);
        TheaterController.addTheater(pvrTheaterDelhi);

        /*
         * 3. Create Shows
         */
        Show inoxMorningShowToday = new Show(
                baahubali,
                inoxScreen1,
                LocalDate.now(),
                LocalTime.of(8, 0)
        );

        Show inoxAfternoonShowToday = new Show(
                baahubali,
                inoxScreen1,
                LocalDate.now(),
                LocalTime.of(15, 0)
        );

        Show inoxEveningShowToday = new Show(
                avengers,
                inoxScreen1,
                LocalDate.now(),
                LocalTime.of(18, 0)
        );

        Show pvrMorningShowTomorrow = new Show(
                baahubali,
                pvrScreen1,
                LocalDate.now().plusDays(1),
                LocalTime.of(9, 0)
        );

        /*
         * 4. Attach shows to screens
         */
        inoxScreen1.addShow(inoxMorningShowToday);
        inoxScreen1.addShow(inoxAfternoonShowToday);
        inoxScreen1.addShow(inoxEveningShowToday);

        pvrScreen1.addShow(pvrMorningShowTomorrow);
    }

    /*
     * USER FLOW (END TO END)
     */
    private void userFlow() {

        // User enters system
        User user = new User("U1", "Shrayansh");

        System.out.println("User logged in: Shrayansh");

        // 1. User selects city
        City selectedCity = City.BANGALORE;

        System.out.println("Selected City: " + selectedCity);

        // 2. Select date
        LocalDate selectedDate = LocalDate.now();

        System.out.println("Selected Date: " + selectedDate);

        // 3. Find movies running in the selected city and date
        Set<Movie> movies = TheaterController.getMovies(
                selectedCity,
                selectedDate
        );

        System.out.println("Movies available:");

        movies.forEach(m -> System.out.println(" - " + m.getName()));

        // 4. User selects movie
        Movie selectedMovie = movies.iterator().next();

        System.out.println("Selected Movie: " + selectedMovie.getName());

        // 5. Find Theaters showing the selected movie
        List<Theater> Theaters = TheaterController.getTheaters(
                selectedCity,
                selectedMovie,
                selectedDate
        );

        System.out.println("Theaters available:");

        Theaters.forEach(t -> System.out.println(" - " + t.getName()));

        // 6. User selects Theater
        Theater selectedTheater = Theaters.get(0);

        System.out.println("Selected Theater: " + selectedTheater.getName());

        // 7. Find shows for selected movie, date and Theater
        List<Show> shows = TheaterController.getShows(
                selectedMovie,
                selectedDate,
                selectedTheater
        );

        System.out.println("Shows available:");

        shows.forEach(s ->
                System.out.println(" - " + s.getStartTime())
        );

        // 8. User selects show
        Show selectedShow = shows.get(0);

        System.out.println("Selected Show Time: " + selectedShow.getStartTime());

        // 9. User selects seats
        List<Integer> selectedSeats = List.of(1, 2, 3);

        System.out.println("Selected Seats: " + selectedSeats);

        // 10. Booking + Payment
        Booking booking = bookingController.createBooking(
                user,
                selectedShow,
                selectedSeats
        );

        System.out.println("BOOKING SUCCESSFUL");
        System.out.println("Booking ID: " + booking.getBookingId());
    }

    /*
     * Create 20 seats
     */
    private List<Seat> createSeats() {

        List<Seat> seats = new ArrayList<>();

        for (int i = 1; i <= 20; i++) {
            seats.add(new Seat(i, SeatCategory.SILVER));
        }

        return seats;
    }
}