import java.util.*;

/**
 * ServerInterface
 *
 * An interface file that defines methods for
 * server. Implemented by Server.java
 *
 * @author Shane Woloszyn, L01
 *
 * @version 11/24/2025
 */

public interface ServerInterface {

    void handleClient() throws Exception;

    void sendMessage(String message);

    String receiveMessage() throws Exception;

    void startServer(int port) throws Exception;

    void close() throws Exception;
}
