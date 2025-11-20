import java.io.*;
import java.net.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;

public class server implements Runnable{
    public static void main(String[] args) throws IOException{
        //Starting Server
        ServerSocket serverSocket = new ServerSocket(4242);  
        System.out.println("Waiting for client to connect...");
        Socket socket = serverSocket.accept();
        System.out.println("Client connected...");

        //Read input from Client and write input to client
        BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter writer = new PrintWriter(socket.getOutputStream());
        
        //Reading in Database
        BufferedReader fileReaderReser = new BufferedReader(new FileReader("database/reservations.txt"));
        BufferedReader fileReaderUsers = new BufferedReader(new FileReader("database/users.txt"));

        //Writing to Database
        PrintWriter printWriterReser = new PrintWriter(new FileWriter("database/reservations.txt"));
        PrintWriter printWriterUsers = new PrintWriter(new FileWriter("database/users.txt"));

        //reservation driver
        if(reader.readLine().equals("1")) {
            //sends username text
            writer.write("Username for the reservation:");
            writer.println();
            writer.flush();
            //reads username input
            String username = reader.readLine();

            //sends party size text
            writer.write("Party size of reservation:");
            writer.println();
            writer.flush();
            //reads party size input
            String partySizeStr = reader.readLine();
            int partySize = Integer.parseInt(partySizeStr);

            //sends date of reservation textDate of reservation (Write as yyyy-mm-dd):");
            writer.write("Date of reservation (Write as yyyy-mm-dd):");
            writer.println();
            writer.flush();
            //reads date input
            String date = reader.readLine();

            //sends time of reservation textDate of reservation (Write as yyyy-mm-dd):");
            writer.write("Time of reservation (Write as hh:mm):");
            writer.println();
            writer.flush();
            //reads time input
            String time = reader.readLine();

            LocalDateTime dateTime = LocalDateTime.of(LocalDate.parse(date), LocalTime.parse(time));

            String[] seats = new String[partySize];
            int count = 0;
            ArrayList<String> seatsTaken = Reservation.getSeatsTaken(dateTime);
            System.out.println(seatsTaken);
            while (count < seats.length) {
                writer.write("Select seat " + (count + 1) + " (e.g. '4B'): ");
                writer.println();
                writer.flush();
                String seat = reader.readLine();
                if (!Reservation.isValidSeat(seat)) {
                    System.out.println("Error, invalid seat name!");
                } else if (seatsTaken == null || !seatsTaken.contains(seat)) {
                    seats[count++] = seat;
                    seatsTaken.add(seat);
                } else System.out.println("Error, seat already taken please pick another seat!");

            }
            Reservation reservation = new Reservation(username, partySize, 10, dateTime, seats);
            reservation.writeToFile();


            //userdriver.java
            if(reader.readLine().equals("L") || reader.readLine().equals("R")) {
                boolean done = false;

                while(!done) {
                    if (reader.readLine().equals("L")) {
                        writer.write("Please choose how you would like to sign in. Type P to sign in with passkey.Type U to sign in with username and password. (U/P)");
                        writer.println();
                        writer.flush();
                        
                        String input = reader.readLine();
                        if (input.equals("U")) {
                            writer.write("Please enter your username:");
                            writer.println();
                            writer.flush();
                            String username2 = reader.readLine();
                            writer.write("Please enter your password:");
                            writer.println();
                            writer.flush();
                            String password = reader.readLine();
                            User user = User.login(username2, password);
                            if (user != null) {
                                String temp = String.format("Successful login. Welcome back: %s.\n", user.getUsername());
                                writer.write(temp);
                                writer.println();
                                writer.flush();
                                done = true;
                            } else {
                                writer.write("Username or Password was incorrect. Please try again.");
                                writer.println();
                                writer.flush();
                            }
                        } else if (input.equals("P")) {
                            writer.write("Please enter your passkey:");
                            writer.println();
                            writer.flush();
                            String passkey = reader.readLine();
                            User user = User.login(passkey);
                            if (user != null) {
                                String temp = String.format("Successful login. Welcome back: %s.\n", user.getUsername());
                                writer.write(temp);
                                writer.println();
                                writer.flush();
                                done = true;
                            } else {
                                writer.write("Passkey was incorrect. Please try again.");
                                writer.println();
                                writer.flush();
                            }
                        } else {
                            writer.write("Please enter a valid option!");
                            writer.println();
                            writer.flush();
                        }
                    } else if (reader.readLine().equals("R")) {
                        String username3;
                        writer.write("Please create your username:");
                        writer.println();
                        writer.flush();
                        do {
                            username3 = reader.readLine();
                            if (User.userExists(username3)) {
                                writer.write("Username taken, please try again!");
                                writer.println();
                                writer.flush();
                            }
                        } while (User.userExists(username3));
                        writer.write("Please create your password:");
                        writer.println();
                        writer.flush();
                        String password = reader.readLine();
                        User user = User.addUser(username, password);
                        writer.write("Account was created successfully!");
                        writer.println();
                        writer.flush();
                        done = true;
                    } else {
                        writer.write("Please enter a valid option!");
                        writer.println();
                        writer.flush();
                    }
                }
            }
        }
    }   
}

