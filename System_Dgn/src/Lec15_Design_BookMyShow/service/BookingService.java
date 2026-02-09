package Lec15_Design_BookMyShow.service;

import Lec15_Design_BookMyShow.entities.Booking;
import Lec15_Design_BookMyShow.entities.Payment;
import Lec15_Design_BookMyShow.entities.Show;
import Lec15_Design_BookMyShow.entities.User;
import Lec15_Design_BookMyShow.enums.PaymentStatus;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class BookingService {

    private final Map<UUID, Booking> bookings = new HashMap<>();

    public Booking book(User user, Show show, List<Integer> seats) {

        // Step 1: Lock seats
        if (!show.lockSeats(seats)) {
            throw new RuntimeException("Seat unavailable");
        }

        // Step 2: Process payment
        Payment payment = new Payment(PaymentStatus.SUCCESS);

        // Step 3: Confirm or release seats
        if (payment.getStatus() == PaymentStatus.SUCCESS) {

            show.confirmSeats(seats);

            // Step 4: Create booking
            Booking booking = new Booking(user, show, seats, payment);

            // Step 5: Store booking
            bookings.put(booking.getBookingId(), booking);

            return booking;

        } else {

            show.releaseSeats(seats);

            throw new RuntimeException("Payment failed");
        }
    }

    public Booking getBooking(UUID bookingId) {
        return bookings.get(bookingId);
    }

    public List<Booking> getBookingsForUser(User user) {

        return bookings.values()
                .stream()
                .filter(b -> b.getUser().equals(user))
                .toList();
    }
}