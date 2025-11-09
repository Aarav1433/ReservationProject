import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class UserTest {
    private String testUsername = "alicia_keys";
    private String testPassword = "password1234";
    private String testPasskey;
    private final String testFile = "test_files/users.txt";
    private User testUser;

    /**
     * Creates an account with the pre-defined
     * credentials for a test user before each test.
     * @throws IOException
     */
    @Before
    public void setUp() throws IOException {
        // delete test file if it exists
        File file = new File(testFile);
        if (file.exists()) {
            file.delete();
        }

        testUser = User.addUser(testUsername, testPassword, testFile);
        // Add null check
        if (testUser == null) {
            fail("Failed to create test user in setUp");
        }
        testPasskey = testUser.getUniquePasskey();
    }

    /**
     * Cleans up after each test
     */
    @After
    public void tearDown() {
        File file = new File(testFile);
        if (file.exists()) {
            file.delete();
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
        List<String> lines = Files.readAllLines(Path.of(testFile));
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
        User.printUserInfo(testFile);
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
        User loggedInUser = User.login("alicia_keys", "password1234", testFile);

        assertNotNull(loggedInUser);
        assertEquals(testUser.getUsername(), loggedInUser.getUsername());
        assertEquals(testUser.getPassword(), loggedInUser.getPassword());
        assertEquals(testUser.getUniquePasskey(), loggedInUser.getUniquePasskey());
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

    /**
     * Tests that null username is rejected
     */
    @Test
    public void testAddUserNullUsername() throws IOException {
        User user = User.addUser(null, "password", testFile);
        assertNull(user);
    }

    /**
     * Tests that null password is rejected
     */
    @Test
    public void testAddUserNullPassword() throws IOException {
        User user = User.addUser("username", null, testFile);
        assertNull(user);
    }

    /**
     * Tests that empty username is rejected
     */
    @Test
    public void testAddUserEmptyUsername() throws IOException {
        User user = User.addUser("", "password", testFile);
        assertNull(user);
    }

    /**
     * Tests that empty password is rejected
     */
    @Test
    public void testAddUserEmptyPassword() throws IOException {
        User user = User.addUser("username", "", testFile);
        assertNull(user);
    }

    /**
     * Tests that username with comma is rejected (breaks CSV)
     */
    @Test
    public void testAddUserUsernameWithComma() throws IOException {
        User user = User.addUser("user,name", "password", testFile);
        assertNull(user);
    }

    /**
     * Tests login with null username
     */
    @Test
    public void testLoginNullUsername() throws IOException {
        User user = User.login(null, "password", testFile);
        assertNull(user);
    }

    /**
     * Tests login with null password
     */
    @Test
    public void testLoginNullPassword() throws IOException {
        User user = User.login("username", null, testFile);
        assertNull(user);
    }

    /**
     * Tests deleteUser with null username
     */
    @Test
    public void testDeleteUserNullUsername() throws IOException {
        int result = User.deleteUser(null, "password", testFile);
        assertEquals(0, result);
    }
}
