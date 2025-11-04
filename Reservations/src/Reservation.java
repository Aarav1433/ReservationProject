import java.sql.Time;
import java.util.Date;

public class Reservation {
    private User user;
    private Date date;
    private int partySize;
    private Time time;
    private double price;

    public Reservation(User user) {
        this.user = user;
        this.date = new Date();
        this.partySize = 0;
        this.time = new Time(0,0,0);
        this.price = 0;
    }
    public Reservation(Date date, int partySize, Time time, double price, User user) {
        this.user = user;
        this.date = date;
        this.partySize = partySize;
        this.time = time;
        this.price = price;
    }
    public String getUserName() {
        return user.getUsername();
    }
    public Date getDate() {
        return date;
    }
    public void setDate(Date date) {
        this.date = date;
    }
    public int getPartySize() {
        return partySize;
    }
    public void setPartySize(int partySize) {
        this.partySize = partySize;
    }
    public Time getTime() {
        return time;
    }
    public void setTime(Time time) {
        this.time = time;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    public String getStringDate() {
        return date.toString();
    }
    public String getStringTime() {
        return time.toString();
    }
}
