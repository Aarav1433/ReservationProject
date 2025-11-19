import java.io.*;
import java.net.*;

public class Server {

    public static void main(String[] args) throws UnknownHostException, IOException, ClassNotFoundException {

        ServerSocket serverSocket = new ServerSocket(4242);
        System.out.println("Waiting for the client to connect...");
        Socket socket = serverSocket.accept();
        System.out.println("Client connected!");

        BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter writer = new PrintWriter(socket.getOutputStream());

        writer.close();
        reader.close();

    }
}
