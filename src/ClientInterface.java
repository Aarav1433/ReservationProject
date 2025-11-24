import java.util.*;

/**
 * ClientInterface
 *
 * An interface file that defines methods for
 * client. Implemented by Client.java
 *
 * @author Shane Woloszyn, L01
 *
 * @version 11/24/2025
 */

public interface ClientInterface {

    void connect(String host, int port) throws Exception;

    void sendMessage(String message);

    String receiveMessage() throws Exception;

    void close() throws Exception;
}
