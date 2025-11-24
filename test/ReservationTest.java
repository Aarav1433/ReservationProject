import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.*;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

import java.time.LocalDateTime;

/**
 * ReservationTest
 *
 * A file that contains the test cases for Reservation.java
 *
 * @author Archisha Turkane, L01
 *
 * @version 11/10/2025
 */

public class ReservationTest {
    private final String testUsername = "alicia_keys";  // username for setting up test Reservation
    // LocalDateTime value for a test date and time for setting up test Reservation
    private final LocalDateTime testDateTime = LocalDateTime.of(LocalDate.of(2025, 12, 13), LocalTime.of(12, 0));  
    private final int testPartySize = 4;   // party size for setting up test Reservation
    private final double testPrice = 150.00;  // test price for setting up test Reservation
    private final String[] testSeats = {"1A", "2A", "3A"};  // test seats for setting up test Reservation
    private static final File TEST_FILE = new File("testReservations.txt");  // test file for reading and storing data 
    private Reservation testReservation;   // variable that stores test Reservation


    /**
     * Creates a reservation with the pre-defined test
     * credentials for a test reservation.
     */
    @Before
    public void setUp() {
        if (TEST_FILE.exists()) {
            TEST_FILE.delete();
        }

        testReservation = new Reservation(testUsername, testPartySize, testPrice, testDateTime, testSeats);
        testReservation.writeToFile(TEST_FILE);

    }

    /**
     * Cleans up after each test
     */
    @After
    public void tearDown() {
        if (TEST_FILE.exists()) {
            TEST_FILE.delete();
        }
    }

    /**
     * Tests if getter methods returns correct value
     */
    @Test
    public void testGetters() {
        assertEquals(testUsername, testReservation.getUserName());
        assertEquals(testPartySize, testReservation.getPartySize());
        assertEquals(testPrice, testReservation.getPrice(), 0);
        assertEquals(testDateTime, testReservation.getDateTime());
        assertEquals(testSeats, testReservation.getSeats());
    }

    /**
     * tests creating multiple reservations
     */
    @Test
    public void testWriteMultipleReservations() {
        if (TEST_FILE.exists()) {
            TEST_FILE.delete();
        }

        Reservation r1 = new Reservation("Alice", 2, 75.00,
                LocalDateTime.of(2025, 12, 12, 11, 0),
                new String[]{"1A", "2A", "3A"});
        Reservation r2 = new Reservation("Bob", 3, 100.00,
                LocalDateTime.of(2025, 11, 11, 8, 30),
                new String[]{"2B", "3B", "4B"});

        r1.writeToFile(TEST_FILE);
        r2.writeToFile(TEST_FILE);

        try (BufferedReader br = new BufferedReader(new FileReader(TEST_FILE))) {
            String line1 = br.readLine();
            String line2 = br.readLine();

            assertNotNull(line1);
            assertNotNull(line2);
            assertTrue(line1.contains("Alice"));
            assertTrue(line2.contains("Bob"));
        } catch (IOException e) {
            fail("IOException during test: " + e.getMessage());
        }
    }

    /**
     * tests if reservation is created.
     * tests that correct user information is stored
     */
    @Test
    public void testReservation() {
        assertNotNull(testReservation);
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
        List<String> lines = Files.readAllLines(TEST_FILE.toPath());
        assertTrue(lines.get(0).contains(String.format("%s,%d,%.1f,%s,%s", testUsername, testPartySize, testPrice, 
                                                       testDateTime, Arrays.toString(testSeats))));
    }


    /**
     * tests if getSeatsTaken() returns the correct
     * seats on the given dateTime.
     * @throws IOException
     */
    @Test
    public void testGetSeatsTaken() throws IOException {
        assertEquals("[1A, 2A, 3A]", Reservation.getSeatsTaken(testDateTime, TEST_FILE).toString());
        assertEquals(Reservation.getSeatsTaken(LocalDateTime.parse("2025-03-13T11:00"), TEST_FILE).toString(), "[]");
    }

    /**
     * tests readFromFile()
     * @throws FileNotFoundException if file does not exist
     */
    @Test
    public void testReadFromFile() throws FileNotFoundException {

        if (TEST_FILE.exists()) {
            TEST_FILE.delete();
        }
        // Write test data
        testReservation.writeToFile(TEST_FILE);

        Reservation r2 = new Reservation("jaden_smith", 2, 85.00,
                LocalDateTime.of(2025, 12, 26, 19, 00), new String[]{"4C", "4D"});
        r2.writeToFile(TEST_FILE);

        // Read data back
        Reservation[] reservations = Reservation.readFromFile(TEST_FILE);

        assertEquals(2, reservations.length);

        assertEquals("alicia_keys", reservations[0].getUserName());
        assertEquals(4, reservations[0].getPartySize());
        assertEquals(150.00, reservations[0].getPrice(), 0.01);

        assertEquals("jaden_smith", reservations[1].getUserName());
        assertEquals(2, reservations[1].getPartySize());
        assertEquals(85.00, reservations[1].getPrice(), 0.01);
    }

}
