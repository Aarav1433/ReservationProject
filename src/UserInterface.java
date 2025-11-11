import java.io.File;
import java.io.IOException;

/**
  * UserInterface
  *
  * Creates an interface for user accounts.
  * Implemented by User.java
  *
  * @author Archisha Turkane, L01
  *
  * @version 11/10/2025
  *
  */

public interface UserInterface {

    /**
     * Fetches username of this user
     * @return username
     */
    String getUsername();

    /**
     * Fetches password of this user
     * @return password
     */
    String getPassword();

    /**
     * fetches unique passkey of this user
     * @return unique UUID
     */
    String getUniquePasskey();

    /**
     * displays string representation of this user
     * to console
     * @param f file
     * @throws IOException
     */
    void printUserInfo(File f) throws IOException;

    /**
     * returns this user's string representation
     * @return formatted user information
     */
    String toString();


}
