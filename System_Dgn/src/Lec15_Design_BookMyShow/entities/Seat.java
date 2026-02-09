package Lec15_Design_BookMyShow.entities;

import Lec15_Design_BookMyShow.enums.SeatCategory;

import java.util.PrimitiveIterator;

public class Seat {
    private final int seatId;
    private final SeatCategory seatCategory;

    public Seat(int seatId, SeatCategory seatCategory){
        this.seatCategory=seatCategory;
        this.seatId=seatId;
    }

    public int getSeatId(){
        return seatId;
    }
}
