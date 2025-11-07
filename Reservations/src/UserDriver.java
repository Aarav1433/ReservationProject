import java.io.IOException;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.time.LocalTime;
import java.time.LocalDate;

public class UserDriver {


    public static final String WELCOME_MESSAGE = "Welcome to the Movie Theater Reservations! Select an Option Below:\n" +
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
                LocalDate date = LocalDate.parse(input.next());

                System.out.println("Time of reservation (Write as hh:mm):");
                LocalTime time = LocalTime.parse(input.next());

                String[] seats = new String[partySize];
                int count = 0;
                while (count < seats.length) {
                    System.out.println("Select seat "+ (count + 1) +" (e.g. '4B'): ");
                    String seat = input.next();
                    seats[count++] = seat;
                }

                Reservation reservation = new Reservation(username,partySize,10,date,time,seats);
                reservation.writeToFile();






        }









    }
}
