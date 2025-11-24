/**
*
* MovieTheater
*
* This Class represents the movie theater that the reservations are held in.
*
* @author 
*
* @version 11/10/25
*
*/

public class MovieTheater implements MovieTheaterInterface {
    private Reservation[][] seats = new  Reservation[4][10];

    @Override
    public void printSeats() {
        System.out.println("--------------------");
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j] == null) {
                    System.out.print("* ");
                } else System.out.print("X ");
            }
            System.out.println();
        }
    }

    @Override
    public double getSeatPrice() {
        System.out.println("Seats taken: " + getSeatsReserved());
        return Math.round((19 + Math.pow(10, ((double) getSeatsReserved() / 28))) * 100.0) / 100.0;
    }

    @Override
    public int getSeatsReserved() {
        int numSeats = 0;
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j] != null) {
                    numSeats++;
                }
            }
        }
        return numSeats;
    }

    @Override
    public int getSeatsLeft() {
        return 40 - getSeatsReserved();
    }

    @Override
    public void reserveSeat(int row, int col, Reservation reservation) {
        if (row < 0 || row >= seats.length || col < 0 || col >= seats[0].length) {
            throw new IndexOutOfBoundsException("Invalid seat coordinates");
        }
        seats[row][col] = reservation;
    }
}


