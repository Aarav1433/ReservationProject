package src;

import java.io.*;
import java.util.ArrayList;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

/**
 * This class represents a Reservation that a User can make,
 * storing username, party size, price, datetime, and seats reserved.
 *
 * @version 11-09-2025
 *
 */
public class Reservation {
    private final String username;
    private int partySize;
    private double price;
    private LocalDateTime dateTime;
    private String[] seats;
    private static File defaultFile = new File("Reservations/reservations.txt");


    public static final String seatNames =
            "1A, 2A, 3A, 4A, 5A, 6A, 7A, 8A, 9A, 10A, " +
                    "1B, 2B, 3B, 4B, 5B, 6B, 7B, 8B, 9B, 10B, " +
                    "1C, 2C, 3C, 4C, 5C, 6C, 7C, 8C, 9C, 10C, " +
                    "1D, 2D, 3D, 4D, 5D, 6D, 7D, 8D, 9D, 10D";

    public Reservation(String username, int partySize, double price, LocalDateTime dateTime, String[] seats) {
        this.username = username;
        this.partySize = partySize;
        this.price = price;
        this.dateTime = dateTime;
        this.seats = seats;
    }

    /**
     * Gets the username of the reservation creator
     * @return username
     */
    public String getUserName() {
        return username;
    }

    /**
     * Ensures the seat selected is valid
     * @param seatName
     * @return
     */
    public static boolean isValidSeat(String seatName) {
        List<String> seatNameList = Arrays.asList(seatNames.split(", "));
        return seatNameList.contains(seatName);

    }

    /**
     * Gets the DateTime object of the reservation
     * @return dateTime
     */
    public LocalDateTime getDateTime() {
        return dateTime;
    }

    /**
     * Gets the party size of the reservation
     * @return partySize
     */
    public int getPartySize() {
        return partySize;
    }

    /**
     * Gets the price of EACH seat in the reservation.
     * @return price
     */
    public double getPrice() {
        return price;
    }

    /**
     * Gets the array of seats that are reserved
     * @return seats
     */
    public String[] getSeats() {
        return seats;
    }

    /**
     * Method overload for getSeatsTaken()
     * @param dateTime
     * @return ArrayList of seats
     * @throws FileNotFoundException
     */
    public static ArrayList<String> getSeatsTaken(LocalDateTime dateTime) throws FileNotFoundException {
        return getSeatsTaken(dateTime, defaultFile);
    }

    /**
     * Gets the seats taken for a specific date and time at the theater.
     * Does this by reading the reservations file and finds all the reservations with the
     * same date and time, then returns a list of the seats that are unavailable
     * @param dateTime
     * @param file
     * @return ArrayList of seats
     * @throws FileNotFoundException
     */
    public static ArrayList<String> getSeatsTaken(LocalDateTime dateTime, File file) throws FileNotFoundException {
        ArrayList<Reservation> reservationsOnDate = new ArrayList<>();
        Reservation[] reservations = readFromFile(file);
        if (reservations == null) {
            return new ArrayList<>();
        }
        for (Reservation reservation : reservations) {
            if (reservation.getDateTime().equals(dateTime)) {
                reservationsOnDate.add(reservation);
            }
        }

        ArrayList<String> seatsTaken = new ArrayList<>();
        for (Reservation reservation : reservationsOnDate) {
            for (String seat : reservation.getSeats()) {
                seatsTaken.add(seat.trim());
            }
        }
        return seatsTaken;
    }

    /**
     * Method overload for writeToFile()
     */
    public void writeToFile() {
        writeToFile(defaultFile);
    }

    /**
     * writes the current reservation object to the file in the format below:
     * username, party_size, price, date_time, seats
     * @param f
     */
    public void writeToFile(File f) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(f, true))){
            String details = "";
            details += username + "," + partySize + "," + price + "," + dateTime + "," + Arrays.toString(seats) + "\n";
            pw.write(details);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Helper method that gets a seat array based on the string format in
     * the reservations text file
     * @param line
     * @return Array of seats
     */
    public static String[] getSeatArray(String line) {
        String arrayAsString = line.substring(line.indexOf("[") + 1, line.indexOf("]"));
        String[] array = arrayAsString.trim().split(",");
        return array;
    }

    /**
     * Opens the file and iterates through each line, and declares each of the variables
     * inside the file
     * @param f
     * @return Reservation[]
     * @throws FileNotFoundException
     */
    public static Reservation[] readFromFile(File f) throws FileNotFoundException {
        ArrayList<Reservation> reservations = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line = br.readLine();
            if (line == null || line.isEmpty()) {
                return null;
            }
            while (line != null) {
                String username = line.split(",")[0];
                int partySize = Integer.parseInt(line.split(",")[1]);
                double price = Double.parseDouble(line.split(",")[2]);
                LocalDateTime dateTime = LocalDateTime.parse(line.split(",")[3]);
                String[] seats = getSeatArray(line);
                reservations.add(new Reservation(username, partySize, price, dateTime, seats));
                line = br.readLine();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return reservations.toArray(new Reservation[0]);
    }

    /**
     * Prints the reservation object in a user-friendly format
     * @return String
     */
    public String toString(){
        return String.format("Reservation name: %s, Party size: %d, Price: $%.2f, DateTime: %s, Seats: %s", username, partySize, price, dateTime, Arrays.toString(seats));
    }
}