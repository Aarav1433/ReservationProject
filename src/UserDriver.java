package src;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalTime;
import java.time.LocalDate;

public class UserDriver {

    public static void main(String[] args) throws IOException {

        String defaultUserFile = "database/users.txt";

        LocalDate date = LocalDate.of(2025, 1, 13);
        LocalTime time = LocalTime.of(23, 25);
        Scanner scanner = new Scanner(System.in);
        // Temporary main method to test login system
        System.out.println("Hello! Returning users type L/l to login. New users type R/r to register.\nQuit by typing Q/q");
        boolean done = false;
        while (!done) {
            String input = scanner.nextLine();
            input = input.toUpperCase();

            if (input.equals("L")) {
                while (!done) {
                    System.out.println("Please choose how you would like to sign in. Type P/p to sign in with passkey." +
                            "Type U/u to sign in with username and password.\nQuit by typing Q/q.");
                    input = scanner.nextLine();
                    input = input.toUpperCase();

                    if (input.equals("U")) {
                        System.out.println("Please enter your username:");
                        String username = scanner.nextLine();
                        System.out.println("Please enter your password:");
                        String password = scanner.nextLine();
                        User user = User.login(username, password, defaultUserFile);
                        if (user != null) {
                            System.out.printf("Successful login. Welcome back: %s.\n", user.getUsername());
                            done = true;
                        } else {
                            System.out.println("Username or Password was incorrect. Please try again.");
                        }
                    } else if (input.equals("P")) {
                        System.out.println("Please enter your passkey:");
                        String passkey = scanner.nextLine();
                        User user = User.login(passkey, defaultUserFile);
                        if (user != null) {
                            System.out.printf("Successful login. Welcome back: %s.\n", user.getUsername());
                            done = true;
                        } else {
                            System.out.println("Passkey was incorrect. Please try again.");
                        }
                    } else if (input.equals("Q")) {
                        break;
                    } else {
                        System.out.println("Please enter a valid option!");
                    }
                }

            } else if (input.equals("R")) {
                String username;
                System.out.println("Please create your username:");
                do {
                    username = scanner.nextLine();
                    if (User.userExists(username, defaultUserFile)) {
                        System.out.println("Username taken, please try again!");
                    }
                } while (User.userExists(username, defaultUserFile));
                System.out.println("Please create your password:");
                String password = scanner.nextLine();
                User user = User.addUser(username, password, defaultUserFile);
                System.out.println("Account was created successfully!");
                System.out.printf("Please store this unique passkey in a safe place: %s." +
                        "If you ever forget your username or password you may use this to login!\n",
                        user.getUniquePasskey());
                done = true;
            } else if (input.equals("Q")) {
                break;
            } else {
                System.out.println("Please enter a valid option!");
            }
        }
    }
}
