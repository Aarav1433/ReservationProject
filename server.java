import java.io.*;
import java.net.*;

public class server implements Runnable{
    //Starting Server
    ServerSocket serverSocket = new ServerSocket(4242);  
    Socket socket = serverSocket.accept();
    //BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
    //PrintWriter writer = new PrintWriter(socket.getOutputStream());
    
    //Reading in Database
    BufferedReader fileReaderReser = new BufferedReader(new FileReader("reservations.txt"));
    BufferedReader fileReaderUsers = new BufferedReader(new FileReader("users.txt"));

    //Writing to Database
    PrintWriter printWriterReser = new PrintWriter(new FileWriter("reservations.txt"));
    PrintWriter printWriterUsers = new PrintWriter(new FileWriter("users.txt"));

    
}

