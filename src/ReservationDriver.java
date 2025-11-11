import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalTime;
import java.time.LocalDate;

/**
 * Runner file to demonstrate the control flow of the
 * Reservation half of our application
 *
 *@author Carson Chan
 *@version 1.0
 */
public class ReservationDriver {

    public static final String WELCOME_MESSAGE = 
        "Welcome to the Movie Theater Reservations! Select an Option Below:\n" 
        +
        "1: Create a new Reservation\n" +
        "2: Delete a reservation\n" +
        "3: See reservations\n";
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);

        int choice;
        do {
            System.out.println(WELCOME_MESSAGE);
            choice = input.nextInt();
        } while (choice < 1 && choice > 3);
        switch (choice) {
            case 1:
                System.out.println("Username for the reservation:");
                String username = input.next();

                System.out.println("Party Size of reservation:");
                int partySize = input.nextInt();

                System.out.println("Date of reservation (Write as yyyy-mm-dd):");
                String date  = input.next();

                System.out.println("Time of reservation (Write as hh:mm):");
                String time = input.next();
                LocalDateTime dateTime = LocalDateTime.of(LocalDate.parse(date), LocalTime.parse(time));

                String[] seats = new String[partySize];
                int count = 0;
                ArrayList<String> seatsTaken = Reservation.getSeatsTaken(dateTime);
                System.out.println(seatsTaken);
                while (count < seats.length) {
                    System.out.println("Select seat " + (count + 1) + " (e.g. '4B'): ");
                    String seat = input.next();
                    if (!Reservation.isValidSeat(seat)) {
                        System.out.println("Error, invalid seat name!");
                    } else if (seatsTaken == null || !seatsTaken.contains(seat)) {
                        seats[count++] = seat;
                        seatsTaken.add(seat);
                    } else System.out.println("Error, seat already taken please pick another seat!");

                }

                Reservation reservation = new Reservation(username, partySize, 10, dateTime, seats);
                reservation.writeToFile();


        }









    }
}
