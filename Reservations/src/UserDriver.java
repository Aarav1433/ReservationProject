import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalTime;
import java.time.LocalDate;

public class UserDriver {

    public static void main(String[] args) throws IOException {

        LocalDate date = LocalDate.of(2025, 1, 13);
        LocalTime time = LocalTime.of(23, 25);
        Reservation reservation = new Reservation("BillyBob",6,20,date,time);
        reservation.writeToFile();
        Reservation[] reservations = Reservation.readFromFile();
        for (Reservation reservation1 : reservations) {
            System.out.println(reservation1);
        }




    }
}
