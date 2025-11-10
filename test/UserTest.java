import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.*;
import java.nio.file.Files;
import java.util.List;

/**
 * UserTest
 *
 * A file that contains test cases for User.java
 *
 * @author Archisha Turkane, L01
 *
 * @version 11/10/2025
 */


public class UserTest {
    private String testUsername = "alicia_keys";  // username for setting up test User
    private String testPassword = "password1234";  // password for setting up test User
    private String testPasskey;  // passkey for setting up test User
    private final File testFile = new File("test.txt");  // file for storing the data produced by tests
    private User testUser;    // User variable for setting up test User

    /**
     * Creates an account with the pre-defined test
     * credentials for a test user.
     * @throws IOException
     */
    @Before
    public void setUp() throws IOException {
        if (testFile.exists()) {
            testFile.delete();
        }

        testUser = User.addUser(testUsername, testPassword, testFile, false);

        BufferedReader br = new BufferedReader(new FileReader(testFile));
        String line = br.readLine();
        testPasskey = line.split(",")[2];
        br.close();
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
     * Tests getUsername() returns correct value
     */
    @Test
    public void testGetUsername() {
        assertEquals(testUsername, testUser.getUsername());
    }

    /**
     * tests if user is created.
     * tests that correct user information is stored
     */
    @Test
    public void testUser() {
        assertNotNull(testUser);
        assertEquals(String.format("Current User: %s%nPassword: %s%nPasskey: %s", testUsername, testPassword,
                testPasskey), testUser.toString());
    }

    /**
     * tests userExists method returns
     * correct value
     * @throws IOException
     */
    @Test
    public void testUserExists() throws IOException {
        assertTrue(User.userExists(testUsername, testFile));
    }

    /**
     * tests if user is stored in file
     * @throws IOException
     */
    @Test
    public void testFileContent() throws IOException {
        List<String> lines = Files.readAllLines(testFile.toPath());
        assertTrue(lines.get(0).contains(String.format("%s,%s", testUsername, testPassword)));
    }

    /**
     * tests if printUserInfo prints correct
     * value to the terminal
     */
    @Test
    public void testPrintUserInfo() throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        testUser.printUserInfo(testFile);
        String temp = out.toString();
        assertTrue(temp.equals(String.format("Username: %s%n", testUsername)));
        System.setOut(System.out);
    }

    /**
     * tests if login() returns the correct
     * user with both the signatures.
     */
    @Test
    public void testLogin() throws IOException {
        assertEquals(testUser.toString(), User.login(testUsername, testPassword, testFile).toString());
        assertEquals(testUser.toString(), User.login(testPasskey, testFile).toString());
    }

    /**
     * tests if deleteUser() returns the correct value.
     * tests if deleteUser() deletes the user passed.
     */
    @Test
    public void testDeleteUser() throws IOException {
        assertEquals(2, User.deleteUser(testUsername, "incorrectPwd", testFile));
        assertEquals(1, User.deleteUser(testUsername, testPassword, testFile));
        assertEquals(0, User.deleteUser(testUsername, testPassword, testFile));
    }
}
