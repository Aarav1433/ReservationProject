import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client implements Runnable {
    private static int port;
    private static String host;
    private boolean automated = false;
    public Client(String host, int port) {
        this.host = host;
        this.port = port;
        this.automated = false;

    }

    public Client(String host, int port, boolean automated) {
        this.host = host;
        this.port = port;
        this.automated = automated;

    }

    public static void main(String[] args) throws UnknownHostException, IOException, ClassNotFoundException {
        new Thread(new Client("localhost",4242)).start();

    }
    /**
     * Runs this operation.
     */
    @Override
    public void run() {
            try (Socket socket = new Socket(host, port);
                BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter writer = new PrintWriter(socket.getOutputStream(), true)) {
                if (!automated) {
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
                }
                else {
                    System.out.println(reader.readLine());
                    writer.println("L");
                    System.out.println(reader.readLine());
                    writer.println("U");
                    System.out.println(reader.readLine());
                    writer.println("ouwr");
                    System.out.println(reader.readLine());
                    writer.println("3o2u3r");
                    System.out.println(reader.readLine());
                    writer.println("admin");
                    System.out.println(reader.readLine());
                    writer.println(4);
                    System.out.println(reader.readLine());
                    writer.println("2023-12-13");
                    System.out.println(reader.readLine());
                    writer.println("11:00");
                    System.out.println(reader.readLine());
                    writer.println("1A");
                    System.out.println(reader.readLine());
                    writer.println("2A");
                    System.out.println(reader.readLine());
                    writer.println("3A");
                    System.out.println(reader.readLine());
                    writer.println("4A");
                    System.out.println(reader.readLine());
                    System.out.println(reader.readLine());
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
