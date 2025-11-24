import java.io.*;
import java.net.*;
import java.util.Scanner;

/**
 *
 * Client
 *
 * Represents the client-side of the program.
 * Manages the connection to the server and sends requests.
 *
 * @author
 *
 * @version 11/24/25
 */

public class Client implements ClientInterface {

    public static void main(String[] args) throws UnknownHostException, IOException, ClassNotFoundException {
        Scanner scan = new Scanner(System.in);

        Socket socket = new Socket("localhost", 4242);

        BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);

        Scanner userEntry = new Scanner(System.in);
        String fromServer = "";
        while (true) {
            fromServer = reader.readLine();
            System.out.println("SERVER: " + fromServer);

            // Check if server sent a "Bye" message to stop the loop
            if (fromServer.startsWith("Bye")) {
                break;
            }

            // 2. Get User Input
            String fromUser = userEntry.nextLine();

            // 3. Send Response to Server
            writer.println(fromUser);
        }

        writer.close();
        reader.close();

    }
}
