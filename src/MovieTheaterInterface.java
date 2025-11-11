/**
 * MovieTheaterInterface
 *
 * An interface file that defines methods for
 * the movie theater seat map.
 * Implemented by MovieTheater.java
 *
 * @author Archisha Turkane, L01
 *
 * @version 11/10/2025
 */

public interface MovieTheaterInterface {

    /**
     * Displays the seating arrangement to the
     * console - available seats [*] and
     * reserved seats [X]
     */
    void printSeats();

    /**
     * returns the selected seat's price,
     * which is changed based on the demand.
     * Price increases according to the formula:
     * 19 + 10^(seatsReserved / 28)
     * @return price of selected seat, to 2 decimal places
     */
    double getSeatPrice();

    /**
     * returns number of seats reserved
     * @return number of reserved seats
     */
    int getSeatsReserved();

    /**
     * returns number of seats available
     * @return number of available seats
     */
    int getSeatsLeft();

    /**
     * assigns the seat map at given
     * row and column values
     * to the Reservation object
     * @param row the row number
     * @param col the column number
     * @param reservation the Reservation object
     */
    void reserveSeat(int row, int col, Reservation reservation);
}
