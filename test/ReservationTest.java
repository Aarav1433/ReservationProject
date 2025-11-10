import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class ReservationTest {
    private Reservation reservation;
    private static final String TEST_FILE = "test_files/reservations.txt";

    /**
     * Creates a reservation with the pre-defined
     * values for a test user before each test.
     */
    @Before
    public void setUp() {
        // Create a test reservation before each test
        reservation = new Reservation(
                "alicia_keys",
                4,
                150.00,
                LocalDate.of(2025, 12, 25),
                LocalTime.of(18, 30)
        );

        // delete test file if it exists
        File testFile = new File(TEST_FILE);
        if (testFile.exists()) {
            testFile.delete();
        }
    }

    @After
    public void tearDown() {
        // delete test file after each test
        File testFile = new File(TEST_FILE);
        if (testFile.exists()) {
            testFile.delete();
        }
    }

    /**
     * the following tests test
     * getters
     */
    @Test
    public void testConstructor() {
        assertEquals("alicia_keys", reservation.getUserName());
        assertEquals(4, reservation.getPartySize());
        assertEquals(150.00, reservation.getPrice(), 0.01);
        assertEquals(LocalDate.of(2025, 12, 25), reservation.getDate());
        assertEquals(LocalTime.of(18, 30), reservation.getTime());
    }

    @Test
    public void testGetUserName() {
        assertEquals("alicia_keys", reservation.getUserName());
    }

    @Test
    public void testGetPartySize() {
        assertEquals(4, reservation.getPartySize());
    }

    @Test
    public void testGetPrice() {
        assertEquals(150.00, reservation.getPrice(), 0.01);
    }

    @Test
    public void testGetDate() {
        assertEquals(LocalDate.of(2025, 12, 25), reservation.getDate());
    }

    @Test
    public void testGetTime() {
        assertEquals(LocalTime.of(18, 30), reservation.getTime());
    }

    /**
     * the following tests test
     * setters
     */
    @Test
    public void testSetPartySize() {
        reservation.setPartySize(6);
        assertEquals(6, reservation.getPartySize());
    }

    @Test
    public void testSetPrice() {
        reservation.setPrice(200.50);
        assertEquals(200.50, reservation.getPrice(), 0.01);
    }

    @Test
    public void testSetDateWithLocalDate() {
        LocalDate newDate = LocalDate.of(2026, 1, 15);
        reservation.setDate(newDate);
        assertEquals(newDate, reservation.getDate());
    }

    @Test
    public void testSetDateWithInts() {
        reservation.setDate(2026, 6, 15);
        assertEquals(LocalDate.of(2026, 6, 15), reservation.getDate());
    }

    @Test
    public void testSetDateWithStrings() {
        reservation.setDate("2026", "7", "20");
        assertEquals(LocalDate.of(2026, 7, 20), reservation.getDate());
    }

    @Test
    public void testSetTimeWithLocalTime() {
        LocalTime newTime = LocalTime.of(20, 45);
        reservation.setTime(newTime);
        assertEquals(newTime, reservation.getTime());
    }

    @Test
    public void testSetTimeWithInts() {
        reservation.setTime(19, 15);
        assertEquals(LocalTime.of(19, 15), reservation.getTime());
    }

    @Test
    public void testSetTimeWithStrings() {
        reservation.setTime("21", "30");
        assertEquals(LocalTime.of(21, 30), reservation.getTime());
    }

    /**
     * tests if file is created
     * and is written to
     * in writeToFile()
     */
    @Test
    public void testWriteToFile() {
        reservation.writeToFile(TEST_FILE);

        File file = new File(TEST_FILE);
        assertTrue("File should be created", file.exists());
        assertTrue("File should not be empty", file.length() > 0);
    }

    /**
     * tests creating multiple reservations
     */
    @Test
    public void testWriteMultipleReservations() {
        Reservation r1 = new Reservation("Alice", 2, 75.00,
                LocalDate.of(2025, 11, 10), LocalTime.of(12, 0));
        Reservation r2 = new Reservation("Bob", 3, 100.00,
                LocalDate.of(2025, 11, 11), LocalTime.of(19, 30));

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
     * tests readFromFile()
     * @throws FileNotFoundException if file does not exist
     */
    @Test
    public void testReadFromFile() throws FileNotFoundException {
        // Write test data
        reservation.writeToFile(TEST_FILE);

        Reservation r2 = new Reservation("jaden_smith", 2, 85.00,
                LocalDate.of(2025, 12, 26), LocalTime.of(19, 0));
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

    /**
     * tests if reading from an empty file
     * returns empty Reservation[] object
     * @throws IOException if I/O error occurs during test
     */
    @Test
    public void testReadFromEmptyFile() throws IOException {
        // creates empty file
        new File(TEST_FILE).createNewFile();

        Reservation[] reservations = Reservation.readFromFile(TEST_FILE);
        assertEquals(0, reservations.length);
    }

    /**
     * tests toString()
     */
    @Test
    public void testToString() {
        String expected = "Reservation name: alicia_keys, Party size: 4, Price: $150.00, Date: 2025-12-25, Time: 18:30";
        assertEquals(expected, reservation.toString());
    }

    /**
     * test with incorrect party size value
     */
    @Test
    public void testZeroPartySize() {
        Reservation r = new Reservation("Test", 0, 50.00,
                LocalDate.now(), LocalTime.now());
        assertEquals(1, r.getPartySize());
    }

    /**
     * tests setTime() with hour = 0 and minute = 0
     */
    @Test
    public void testMidnightTime() {
        reservation.setTime(0, 0);
        assertEquals(LocalTime.of(0, 0), reservation.getTime());
    }

    /**
     * tests leap year in setDate()
     */
    @Test
    public void testLeapYearDate() {
        reservation.setDate(2028, 2, 29);
        assertEquals(LocalDate.of(2028, 2, 29), reservation.getDate());
    }
}