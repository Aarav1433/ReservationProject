import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

/**
 * ReservationInterface
 *
 * An interface file that defines methods for
 * reservations. Implemented by Reservation.java
 *
 * @author Archisha Turkane, L01
 *
 * @version 11/10/2025
 */

public interface ReservationInterface {

    /**
     * returns username of this user
     * @return username
     */
    String getUserName();

    /**
     * Gets the reservation date/time
     * @return the date/time of the reservation
     */
    LocalDateTime getDateTime();

    /**
     * Gets the party size for this reservation
     * @return number of people in the party
     */
    int getPartySize();

    /**
     * Gets the price of this reservation
     * @return the total price
     */
    double getPrice();

    /**
     * Gets the array of seats that are reserved
     * @return seats
     */
    String[] getSeats();
    /**
     * writes the current reservation object to the file in the format below:
     * username, party_size, price, date_time, seats
     * @param f
     */
    void writeToFile(File f) throws IOException;

    /**
     * Returns string representation of this reservation
     * @return formatted reservation details
     */
    String toString();
}
