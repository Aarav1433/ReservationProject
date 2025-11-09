package interfaces;

import java.io.IOException;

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
     * @throws IOException
     */
    void printUserInfo() throws IOException;

    /**
     * returns this user's string representation
     * @return formatted user information
     */
    String toString();
}
