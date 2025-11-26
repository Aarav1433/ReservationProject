//import org.junit.Assert;
//import org.junit.Before;
//import org.junit.Test;
//import java.time.LocalDate;
//import java.time.LocalTime;
//import java.time.LocalDateTime;
//
///**
// * MovieTheaterTest
// *
// * A file that contains test cases for MovieTheater.java
// *
// * @author Archisha Turkane, L01
// *
// * @version 11/10/2025
// */
//
//public class MovieTheaterTest {
//    private MovieTheater theater;  // variable for setting up a new MovieTheater object
//
//    /**
//     * Sets up a new MovieTheater instance before each test
//     */
//    @Before
//    public void setUp() {
//        theater = new MovieTheater();
//    }
//
//    /**
//     * Calculates the expected price based on the number of reserved seats
//     * @param reserved number of seats reserved
//     * @return expected price
//     */
//    private double expectedPrice(int reserved) {
//        double total = 19 + Math.pow(10, ((double) reserved / 28.0));
//        return Math.round(total * 100.0) / 100.0;
//    }
//
//    /**
//     * Tests initial state of the theater
//     */
//    @Test
//    public void testInitialState() {
//        Assert.assertEquals(0, theater.getSeatsReserved());
//        Assert.assertEquals(40, theater.getSeatsLeft());
//        Assert.assertEquals(expectedPrice(0), theater.getSeatPrice(), 0.001);
//    }
//
//    /**
//     * Tests reserving seats and verifies counts and price
//     */
//    @Test
//    public void testReserveSeatCountsAndPrice() {
//        Reservation r = new Reservation("alice", 1, 0.0, LocalDateTime.now());
//        theater.reserveSeat(0, 0, r);
//        Assert.assertEquals(1, theater.getSeatsReserved());
//        Assert.assertEquals(39, theater.getSeatsLeft());
//        Assert.assertEquals(expectedPrice(1), theater.getSeatPrice(), 0.001);
//
//        // reserve a few more seats
//        theater.reserveSeat(1, 1, r);
//        theater.reserveSeat(2, 2, r);
//        Assert.assertEquals(3, theater.getSeatsReserved());
//        Assert.assertEquals(37, theater.getSeatsLeft());
//        Assert.assertEquals(expectedPrice(3), theater.getSeatPrice(), 0.001);
//    }
//
//    /**
//     * Tests reserving a seat out of bounds (negative row)
//     */
//    @Test(expected = IndexOutOfBoundsException.class)
//    public void testReserveSeatOutOfBoundsRow() {
//        Reservation r = new Reservation("bob", 2, 0.0, LocalDateTime.now());
//        theater.reserveSeat(-1, 0, r);
//    }
//
//    /**
//     * Tests reserving a seat out of bounds (column too high)
//     */
//    @Test(expected = IndexOutOfBoundsException.class)
//    public void testReserveSeatOutOfBoundsCol() {
//        Reservation r = new Reservation("bob", 2, 0.0, LocalDate.now(), LocalTime.of(18, 30));
//        theater.reserveSeat(0, 10, r); // valid cols are 0..9
//    }
//
//    /**
//     * Tests creating multiple reservations and ensures they don't overwrite each other.
//     * Checks that seat count and price are correct
//     */
//    @Test
//    public void testMultipleReservationsDontOverwrite() {
//        Reservation r1 = new Reservation("user1", 1, 0.0, LocalDate.now(), LocalTime.of(10, 0));
//        Reservation r2 = new Reservation("user2", 2, 0.0, LocalDate.now(), LocalTime.of(11, 0));
//        theater.reserveSeat(0, 0, r1);
//        theater.reserveSeat(0, 1, r2);
//        Assert.assertEquals(2, theater.getSeatsReserved());
//        // price should reflect 2 reserved
//        Assert.assertEquals(expectedPrice(2), theater.getSeatPrice(), 0.001);
//    }
//}
