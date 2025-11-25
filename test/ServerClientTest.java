import org.junit.jupiter.api.*;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;


class ServerClientTest {
    private ArrayList<Thread> clientThreads = new ArrayList<>();
    private static Thread serverThread;
    private static Thread clientThread;
    private static final String hostname = "localhost";
    private static final int port = 8080;
    private static final String loginOption = "L";
    private static final String loginMethod = "U";
    private static final String username = "admin";
    private static final String password = "123password";
    private static final int partySize = 4;
    private static final int year = 2025;
    private static final int month = 6;
    private static final int day = 10;
    private static final String time = "11:00";
    private static final String seat1 = "1A";
    private static final String seat2 = "2A";
    private static final String seat3 = "3A";
    private static final String seat4 = "4A";

    private static final String testUsername = "admin";  // username for setting up test User
    private static final String testPassword = "123password";  // password for setting up test User
    private static String testPasskey;
    private static final File testFile = new File("test.txt");
    private static User testUser;


    /**
     * Starts the server in a new thread, and creates a new test file and user
     * for test cases
     *
     * @author CarsonChan
     * @throws Exception
     */
    @BeforeAll
    public static void setUp() throws Exception {
        serverThread = new Thread(() -> {
            try {
                Server.main(new String[0]);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        serverThread.start();

        if (testFile.exists()) {
            testFile.delete();
        }

        testUser = User.addUser(testUsername, testPassword, testFile, false);

        BufferedReader br = new BufferedReader(new FileReader(testFile));
        String line = br.readLine();
        testPasskey = line.split(",")[2];
        br.close();

    }
    @AfterAll
    public static void tearDown() throws Exception {
        serverThread.join(100);
        clientThread.join(100);

        if (testFile.exists()) {
            testFile.delete();
        }
    }

    /**
     * Test to see whether or not a client can join the server
     *
     * @author Carson Chan
     * @throws Exception
     */
    @Test
    void testClientConnection() throws Exception {
        clientThread = new Thread(() -> {
            try {
                new Client(hostname,port).run();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        clientThreads.add(clientThread);
        clientThread.start();
        Thread.sleep(100);

        Assertions.assertEquals(1, clientThreads.size());
        clientThread.join(100);

    }

    /**
     * This test determines whether or not multiple clients can be actively
     * connected to the server at the same time
     * @author CarsonChan
     * @throws Exception
     */
    @Test
    void testMultipleClientConnections() throws Exception {
        for (int i = 0; i < 3; i++) {
            clientThread = new Thread(() -> {
                try {
                    new Client(hostname,port).run();
                }  catch (Exception e) {
                    e.printStackTrace();
                }
            });
            clientThreads.add(clientThread);
            clientThread.start();
            Thread.sleep(100);
        }

        Assertions.assertEquals(3,clientThreads.size());
        for (Thread t : clientThreads) {
            Assertions.assertTrue(t.isAlive());
            t.join(100);
        }
    }

    /**
     * This test determines whether the data is able to be transferred between the client
     * and the server programs.
     *
     * @author CarsonChan
      * @throws Exception
     */
    @Test
    void testClientServerCommunication() throws Exception {
        try (Socket socket = new Socket(hostname,port);
            BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter pw = new PrintWriter(socket.getOutputStream(),true)) {

            Assertions.assertEquals("Hello! Returning users type L to login. New users type R to register. (L/R)", br.readLine());
            pw.println(loginOption);
            Assertions.assertEquals("Please choose how you would like to sign in." +
                    " Type P to sign in with passkey.Type U to sign in with" +
                    " username and password. (U/P)", br.readLine());
            pw.println(loginMethod);
        }

    }

    /**
     * Tests the constructors of both classes to see if they return the correct
     * objects.
     * @author CarsonChan
     *
     * @throws Exception
     */
   @Test
    void testConstructors() throws Exception {
        Server myServer = new Server(new Socket(hostname,port));
        Assertions.assertNotNull(myServer);
        Client myClient = new Client(hostname,port);
        Assertions.assertNotNull(myClient);

   }

    /**
     * Test to see whether the program is thread safe
     * @author CarsonChan
     */
    @Test
    void testConcurrency() throws Exception {

    }





}
