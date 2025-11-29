import java.io.*;
import java.net.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;

public class Server implements Runnable {
    // Shared lock for all file operations
    private static ArrayList<Socket> clients = new ArrayList<>();
    public static ArrayList<String> seatsTaken;
    Socket socket;
    BufferedReader reader;
    PrintWriter writer;
    ObjectOutputStream oos;

    // Constructor takes the client socket
    public Server(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        try {
            //Read input from Client and write input to client
            reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            writer = new PrintWriter(socket.getOutputStream(), true);
            oos = new  ObjectOutputStream(socket.getOutputStream());

            String line = reader.readLine();
            while (!(line == null) || !line.equals("null")) {
                if (line.endsWith("MAKEUSER")) {
                    User user = User.addUser(line.split(",")[0], line.split(",")[1]);
                    oos.writeObject(user);
                    line = reader.readLine();
                }
                if (line.endsWith("LOGIN")) {
                    User user = User.login(line.split(",")[0], line.split(",")[1]);
                    oos.writeObject(user);
                    line = reader.readLine();
                }
                if (line.endsWith("PASSKEY")) {
                    User user = User.login(line.split(",")[0]);
                    oos.writeObject(user);
                    line = reader.readLine();
                }
                if (line.endsWith("getReservationsForUser")) {
                    oos.writeObject(Reservation.getReservationsForUser(line.split(",")[0]));
                    line = reader.readLine();
                }
                if (line.endsWith("WriteReservationToFile")) {
                    System.out.println("Writing reservation to file");
                    String[] details = line.split(",");
                    Reservation reservation = new Reservation(details[0],
                            Integer.parseInt(details[1]),
                            Double.parseDouble(details[2]),
                            LocalDateTime.parse(details[3])
                            ,Reservation.getSeatArray(line));
                    System.out.println(reservation);
                    reservation.writeToFile();
                    line = reader.readLine();
                }
                if (line.endsWith("getSeatsTaken")) {
                    oos.writeObject(Reservation.getSeatsTaken(LocalDateTime.parse(line.split(",")[0])));
                    line = reader.readLine();
                }
            }


        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Main method to run the server
    public static void main(String[] args) {
       int count = 1;
        try {
            ServerSocket serverSocket = new ServerSocket(4242);
            System.out.println("Server started. Waiting for clients...");

            // Keep accepting new clients
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client " + count++ + " connected!");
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