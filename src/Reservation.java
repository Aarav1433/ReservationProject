import java.io.*;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.LocalTime;

public class Reservation implements Serializable, ReservationInterface {
    private String username;
    private int partySize;
    private double price;
    private LocalDate date;
    private LocalTime time;
    private static String fileName = "database/reservations.txt";

    public Reservation(String username, int partySize, double price, LocalDate date, LocalTime time) {
        this.username = username;
        this.partySize = partySize > 0 ? partySize : 1;  // checks if partySize is positive, if not, default to 1
        this.price = price;
        this.date = date;
        this.time = time;
    }
    
    public String getUserName() {
        return username;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setDate(String year, String month, String day) {
        this.date = LocalDate.of(Integer.parseInt(year),
                Integer.parseInt(month),
                Integer.parseInt(day));
    }

    public void setDate(int year, int month, int day) {
        this.date = LocalDate.of(year, month, day);
    }

    public int getPartySize() {
        return partySize;
    }

    public void setPartySize(int partySize) {
        // checks if partySize is positive, if not, default to 1
        this.partySize = partySize > 0 ? partySize : 1;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public void setTime(String hour, String minute) {
        this.time = LocalTime.of(Integer.parseInt(hour),
                Integer.parseInt(minute));
    }

    public void setTime(int hour, int minute) {
        this.time = LocalTime.of(hour, minute);
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void writeToFile() {
        writeToFile(fileName);
    }

    public void writeToFile(String f) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(f,true))){
            String details = "";
            details += username + "," + partySize + "," + price + "," + date + "," + time;
            pw.println(details);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static Reservation[] readFromFile() throws FileNotFoundException {
        return readFromFile(fileName);
    }

    public static Reservation[] readFromFile(String f) throws FileNotFoundException {
        ArrayList<Reservation> reservations = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line = br.readLine();
            while (line != null) {
                String username = line.split(",")[0];
                int partySize = Integer.parseInt(line.split(",")[1]);
                double price = Double.parseDouble(line.split(",")[2]);
                LocalDate date = LocalDate.parse(line.split(",")[3]);
                LocalTime time = LocalTime.parse(line.split(",")[4]);
                reservations.add(new Reservation(username,partySize,price,date,time));
                line = br.readLine();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return reservations.toArray(new Reservation[0]);
    }

    public String toString(){
        return String.format("Reservation name: %s, Party size: %d, Price: $%.2f, Date: %s, Time: %s",username,partySize,price,date,time);
    }
}
