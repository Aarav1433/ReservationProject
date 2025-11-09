import java.io.*;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

public class Reservation {
    private String username;
    private int partySize;
    private double price;
    private LocalDateTime dateTime;
    private String[] seats;
    private String fileName = "Reservations/reservations.txt";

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
    
    public String getUserName() {
        return username;
    }
    
    public static boolean isValidSeat(String seatName) {
        List<String> seatNameList = Arrays.asList(seatNames.split(", "));
        return seatNameList.contains(seatName);

    }
    
    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public void setDateTime(String day, String month, String year, String hour, String minute) {
        this.dateTime = LocalDateTime.parse(day + "/" + month + "/" + year  + "/" + hour + "/" + minute);
    }

    public void setDateTime(int day, int month, int year, int hour, int minute) {
        this.dateTime = LocalDateTime.of(day, month, year,hour,minute);
    }

    public int getPartySize() {
        return partySize;
    }

    public void setPartySize(int partySize) {
        this.partySize = partySize;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String[] getSeats() {
        return seats;
    }

    public void setSeats(String[] seats) {
        this.seats = seats;
    }

    public static ArrayList<String> getSeatsTaken(LocalDateTime dateTime) throws FileNotFoundException {
        ArrayList<Reservation> reservationsOnDate = new ArrayList<>();
        Reservation[] reservations = readFromFile();
        if (reservations == null) {
            return null;
        }
        for (Reservation reservation : reservations) {
            if (reservation.getDateTime().equals(dateTime)) {
                reservationsOnDate.add(reservation);
            }
        }
        if (reservations == null) {
            return new ArrayList<>();
        }
        ArrayList<String> seatsTaken = new ArrayList<>();
        for (Reservation reservation : reservationsOnDate) {
            for (String seat : reservation.getSeats()) {
                seatsTaken.add(seat.trim());
            }
        }
        return seatsTaken;
    }

    public void writeToFile() {
        writeToFile(fileName);
    }
    
    public void writeToFile(String f) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(f, true))){
            String details = "";
            details += username + "," + partySize + "," + price + "," + dateTime + "," + Arrays.toString(seats) + "\n";
            pw.write(details);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static String[] getSeatArray(String line) {
        String arrayAsString = line.substring(line.indexOf("[") + 1, line.indexOf("]"));
        String[] array = arrayAsString.trim().split(",");
        return array;
    }

    public static Reservation[] readFromFile() throws FileNotFoundException {
        readFromFile(fileName);
    }

    public static Reservation[] readFromFile(String f) throws FileNotFoundException {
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

    public String toString(){
        return String.format("Reservation name: %s, Party size: %d, Price: $%.2f, DateTime: %s", username, partySize, price, dateTime);
    }
}
