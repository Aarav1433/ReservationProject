import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalTime;
import java.time.LocalDate;

public class UserDriver {

    public static void main(String[] args) throws IOException {

        LocalDate date = LocalDate.of(2025, 1, 13);
        LocalTime time = LocalTime.of(23, 25);
        Scanner scanner = new Scanner(System.in);
        // Temporary main method to test login system
        System.out.println("Hello! Returning users type to login: L. New users type to register: R");
        String input = scanner.nextLine();
        if (input.equals("L")) {
            while (true) {
                System.out.println("Please enter your username:");
                String username = scanner.nextLine();
                System.out.println("Please enter your password:");
                String password = scanner.nextLine();

            }

        } else if (input.equals("R")) {
            String username;
            System.out.println("Please create your username:");
            do {
                username = scanner.nextLine();
                System.out.println("Username taken, please try again!");
            } while (User.userExists(username));
        } else {
            System.out.println("Please enter a valid option!");
        }

        User user  = User.addUser("sduifh2244234", "password");




    }
}
