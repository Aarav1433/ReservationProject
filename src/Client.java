import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client implements Runnable {
    private static int port;
    private static String host;
    private BufferedReader reader;
    private Socket socket;
    private PrintWriter writer;
    private ObjectInputStream ois;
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

    public void connect() throws IOException {
        socket = new Socket(host,port);
        reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        writer = new PrintWriter(socket.getOutputStream(), true);
        ois = new ObjectInputStream(socket.getInputStream());

    }
    public void sendMessage(String message) {
       try {
           writer.println(message);
       } catch (Exception e) {
           writer.println();
       }
    }
    public Object readObject() throws IOException {
        try {
            Object obj = ois.readObject();
            System.out.println(obj);
            return obj;
        } catch (ClassNotFoundException e) {
            return null;
        }
    }

    public String readLine() throws IOException {
        return reader.readLine();
    }

    public void close() throws IOException {
        reader.close();
        writer.close();
        if (socket != null) socket.close();
    }

    /**
     * Runs this operation.
     */
    @Override
    public void run() {
            try (Socket socket = new Socket(host, port);
                BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter writer = new PrintWriter(socket.getOutputStream(), true)) {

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



            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
