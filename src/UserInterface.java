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
     * returns this user's string representation
     * @return formatted user information
     */
    String toString();
}
