import java.io.*;
import java.net.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;

public class Server implements Runnable {
    // Shared lock for all file operations
    private static final Object lock = new Object();
    private static ArrayList<Socket> clients = new ArrayList<>();
    Socket socket;
    BufferedReader reader;
    PrintWriter writer;

    // Constructor takes the client socket
    public Server(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        try {
            //Read input from Client and write input to client
            reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            writer = new PrintWriter(socket.getOutputStream(), true);

            writer.println("Hello! Returning users type L to login. New users type R to register. (L/R)");
                //userdriver.java
                String response = reader.readLine();
                if (response.equals("L") || response.equals("R")) {
                    boolean done = false;

                    while (!done) {
                        if (response.equals("L")) {
                            writer.println("Please choose how you would like to sign in. Type P to sign in with"
                                    + " passkey.Type U to sign in with username and password. (U/P)");
                            writer.flush();

                            String input = reader.readLine();
                            if (input == null) {
                                writer.println("Input is null");
                                done = true;
                            } else if (input.equals("U")) {
                                writer.write("Please enter your username:");
                                writer.println();
                                writer.flush();
                                String username2 = reader.readLine();
                                writer.write("Please enter your password:");
                                writer.println();
                                writer.flush();
                                String password = reader.readLine();

                                User user;
                                // Thread-safe file read
                                synchronized (lock) {
                                    user = User.login(username2, password);
                                }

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

                                User user;
                                // Thread-safe file read
                                synchronized (lock) {
                                    user = User.login(passkey);
                                }

                                if (user != null) {
                                    String temp = String.format("Successful login. Welcome back: %s.\n",
                                            user.getUsername());
                                    writer.write(temp + " Press enter to continue.");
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
                        } else if (response.equals("R")) {
                            String username3;
                            writer.write("Please create your username:");
                            writer.println();
                            writer.flush();
                            boolean exists;
                            do {
                                username3 = reader.readLine();

                                // Thread-safe file read
                                synchronized (lock) {
                                    exists = User.userExists(username3);
                                }

                                if (exists) {
                                    writer.write("Username taken, please try again!");
                                    writer.println();
                                    writer.flush();
                                }
                            } while (exists);

                            writer.write("Please create your password:");
                            writer.println();
                            writer.flush();
                            String password = reader.readLine();

                            // Thread-safe file write
                            synchronized (lock) {
                                User user = User.addUser(username3, password);
                            }

                            writer.write("Account was created successfully! Press enter to continue.");
                            writer.println();
                            writer.flush();
                            done = true;
                        } else {
                            writer.write("Please enter a valid option!");
                            writer.println();
                            writer.flush();
                        }
                    }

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
                    ArrayList<String> seatsTaken;

                    // Thread-safe file read
                    synchronized (lock) {
                        seatsTaken = Reservation.getSeatsTaken(dateTime);
                    }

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

                    // Thread-safe file write
                    synchronized (lock) {
                        reservation.writeToFile();
                    }

                }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Main method to run the server
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(8080);
            System.out.println("Server started. Waiting for clients...");

            // Keep accepting new clients
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected!");
                clients.add(clientSocket);
                // Make a new Server for this client and start a thread
                Server server = new Server(clientSocket);
                Thread thread = new Thread(server);
                thread.start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}