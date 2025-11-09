package interfaces;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;

public interface ReservationInterface {

    /**
     * returns username of this user
     * @return username
     */
    String getUserName();

    /**
     * Gets the reservation date
     * @return the date of the reservation
     */
    LocalDate getDate();

    /**
     * Sets the reservation date
     * @param date the new date
     */
    void setDate(LocalDate date);

    /**
     * Gets the party size for this reservation
     * @return number of people in the party
     */
    int getPartySize();

    /**
     * Sets the party size
     * @param partySize number of people
     */
    void setPartySize(int partySize);

    /**
     * Gets the reservation time
     * @return the time of the reservation
     */
    LocalTime getTime();

    /**
     * Sets the reservation time
     * @param time the new time
     */
    void setTime(LocalTime time);

    /**
     * Gets the price of this reservation
     * @return the total price
     */
    double getPrice();

    /**
     * Sets the price of this reservation
     * @param price the new price
     */
    void setPrice(double price);

    /**
     * Writes this reservation to a file
     * @throws IOException if file writing fails
     */
    void writeToFile() throws IOException;

    /**
     * Returns string representation of this reservation
     * @return formatted reservation details
     */
    String toString();
}
