import java.io.IOException;
import java.sql.Time;
import java.util.Date;

public class UserDriver {

    public static void main(String[] args) throws IOException {
        User user = new User("CarsonChan","123");
        System.out.println(user.deleteUser("Carrr"));
        MovieTheater mt = new MovieTheater();
        mt.printSeats();
        System.out.println(mt.getSeatPrice());
        Reservation reservation = new Reservation(user);
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 10; j++) {
                    mt.reserveSeat(i,j,reservation);

            }
        }
        mt.printSeats();
        System.out.println(mt.getSeatsLeft());
        System.out.printf("Seat Price: $%.2f", mt.getSeatPrice());
    }
}
