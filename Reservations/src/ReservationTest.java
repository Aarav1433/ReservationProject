package src;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.io.*;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

import java.time.LocalDateTime;

public class ReservationTest {
    private final String testUsername = "alicia_keys";
    private final LocalDateTime testDateTime = LocalDateTime.of(LocalDate.of(2025,12,13), LocalTime.of(12,0));
    private final int testPartySize = 3;
    private final double testPrice = 10.00;
    private final String[] testSeats = {"1A","2A","3A"};
    private final File testFile = new File("testReservations.txt");
    private Reservation testReservation;


    /**
     * Creates a reservation with the pre-defined test
     * credentials for a test reservation.
     */
    @Before
    public void setUp() {
        if (testFile.exists()) {
            testFile.delete();
        }

        testReservation = new Reservation(testUsername,testPartySize,testPrice,testDateTime,testSeats);
        testReservation.writeToFile(testFile);

    }

    /**
     * Cleans up after each test
     */
    @After
    public void tearDown() {
        if (testFile.exists()) {
            testFile.delete();
        }
    }

    /**
     * Tests if getter methods returns correct value
     */
    @Test
    public void testGetters() {
        assertEquals(testUsername, testReservation.getUserName());
        assertEquals(testPartySize, testReservation.getPartySize());
        assertEquals(testPrice, testReservation.getPrice(),0);
        assertEquals(testDateTime, testReservation.getDateTime());
        assertEquals(testSeats, testReservation.getSeats());
    }


    /**
     * tests if reservation is created.
     * tests that correct user information is stored
     */
    @Test
    public void testReservation() {
        Assert.assertNotNull(testReservation);
        assertEquals(String.format("Reservation name: %s, Party size: %d, Price: $%.2f, DateTime: %s, Seats: %s",
                testUsername, testPartySize, testPrice, testDateTime,
                Arrays.toString(testSeats)), testReservation.toString());
    }


    /**
     * tests if reservation is in file
     * @throws IOException
     */
    @Test
    public void testFileContent() throws IOException {
        List<String> lines = Files.readAllLines(testFile.toPath());
        Assert.assertTrue(lines.get(0).contains(String.format("%s,%d,%.1f,%s,%s", testUsername, testPartySize, testPrice, testDateTime, Arrays.toString(testSeats))));
    }


    /**
     * tests if getSeatsTaken() returns the correct
     * seats on the given dateTime.
     * @throws IOException
     */
    @Test
    public void testGetSeatsTaken() throws IOException {
        assertEquals("[1A, 2A, 3A]", Reservation.getSeatsTaken(testDateTime, testFile).toString());
        assertEquals(Reservation.getSeatsTaken(LocalDateTime.parse("2025-03-13T11:00"), testFile).toString(), "[]");
    }


}
