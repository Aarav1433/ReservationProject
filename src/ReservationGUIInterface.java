import java.io.IOException;

public interface ReservationGUIInterface {

    /**
     * function that goes to the login page
     */
    void openLoginPanel();

    /**
     * Goes to the login page where a user can use their passkey
     */
    void openPasskeyLoginPanel();

    /**
     * Goes to user registration page
     */
    void openRegisterPanel();

    /**
     * Goes to main reservation page and sets the welcome title to the username
     */
    void openReservationPanel();

    /**
     * Uses a hashmap to get the page before the currently open page and goes there.
     */
    void openLastPage();

    /**
     * Ensures that the current page is not a state where the user already isn't logged in,
     * and goes to the login page
     */
    void logout();

    /**
     * Removes all current reservation data from the page to prevent duplication, then calls the server
     * to retrieve all the reservations for the user. Shows the reservations as a formatted list, and
     * creates a delete button that deletes any selected reservation. Then goes to this view page.
     * @throws IOException if client returns object that is not an array of reservations
     */
    void openReservationsViewPanel() throws IOException;

    /**
     * Resets the current selected values in the dropdowns for month, day, year, price, and time.
     * Goes to the reservation book page
     */
    void openReservationBookPanel();

    /**
     * Shows the currently selected data of the user, as well as a button to confirm the reservation.
     */
    void openConfirmReservationPanel();

}
