import java.io.*;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;

public class Reservation implements Serializable {
    private String username;
    private int partySize;
    private double price;
    private LocalDate date;
    private LocalTime time;
    private String[] seats;

    public Reservation(String username, int partySize, double price, LocalDate date, LocalTime time, String[] seats) {
        this.username = username;
        this.partySize = partySize;
        this.price = price;
        this.date = date;
        this.time = time;
        this.seats = seats;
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

    public void setDate(String day, String month, String year) {
        this.date = LocalDate.parse(day + "/" + month + "/" + year);
    }

    public void setDate(int day, int month, int year) {
        this.date = LocalDate.of(day, month, year);
    }

    public int getPartySize() {
        return partySize;
    }

    public void setPartySize(int partySize) {
        this.partySize = partySize;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public void setTime(String minute, String hour) {
        this.time = LocalTime.parse(minute + "/" + hour);
    }

    public void setTime(int minute, int hour) {
        this.time = LocalTime.of(minute, hour);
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



    public void writeToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("Reservations/reservations.txt",true))){
            String details = "\n";
            details += username + "," + partySize + "," + price + "," + date + "," + time + "," + Arrays.toString(seats);
            pw.write(details);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public static String[] getSeatArray(String line) {
        String arrayAsString = line.substring(line.indexOf("[")+1, line.indexOf("]"));
        System.out.println(arrayAsString);
        String[] array = arrayAsString.trim().split(",");
        return array;
    }
    public static Reservation[] readFromFile() throws FileNotFoundException {
        ArrayList<Reservation> reservations = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("Reservations/reservations.txt"))) {
            String line = br.readLine();
            while (line != null) {
                String username = line.split(",")[0];
                int partySize = Integer.parseInt(line.split(",")[1]);
                double price = Double.parseDouble(line.split(",")[2]);
                LocalDate date = LocalDate.parse(line.split(",")[3]);
                LocalTime time = LocalTime.parse(line.split(",")[4]);
                String[] seats = getSeatArray(line);
                reservations.add(new Reservation(username,partySize,price,date,time,seats));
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
