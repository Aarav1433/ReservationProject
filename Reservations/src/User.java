import java.io.*;
import java.util.Arrays;
import java.util.UUID;



public class User {
    private String username;
    private String password;
    private String uniquePasskey;


    public User(String username, String password, String uniquePasskey) throws IOException {
        this.username = username;
        this.password = password;
        this.uniquePasskey = uniquePasskey;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getUniquePasskey() {
        return uniquePasskey;
    }

    public static User addUser(String username, String password) throws IOException {
        if (!userExists(username)) {
            PrintWriter pw = new PrintWriter(new FileWriter("Reservations/users.txt",true));
            //generate a unique id for every account added
            //will be used to allow users to log in a separate way if they forget user/pass
            UUID uuid = UUID.randomUUID();
            pw.write(username + "," + password + "," + uuid.toString() + "\n");
            pw.close();
            return new User(username, password, uuid.toString());
        }
        return null;
    }


    public static boolean userExists(String username) throws IOException {
        try (BufferedReader in = new BufferedReader(new FileReader("Reservations/users.txt"))) {
            String line = in.readLine();

            while (line != null) {
                String user = line.split(",")[0];
                if (user.equals(username)) {
                    return true;
                }
                line = in.readLine();
            }
        } catch (EOFException e) {
            return false;
        }
        return false;
    }

    public  void printUserInfo() throws IOException {
        try (BufferedReader in = new BufferedReader(new FileReader("Reservations/users.txt"))) {
            while (true) {
                String line = in.readLine();
                if (line == null) {
                    break;
                } else {
                    String[] userDetails = line.split(",");
                    System.out.printf("Username: %s, Password: %s, User passkey: %s\n", userDetails[0], userDetails[1], userDetails[2]);
                }
            }
        }

    }

    public static User login(String username, String password) throws IOException {
        try (BufferedReader in = new BufferedReader(new FileReader("Reservations/users.txt"))) {
            String line = in.readLine();
            while (line != null) {
                String user = line.split(",")[0];
                String pass = line.split(",")[1];
                String userId = line.split(",")[2];
                if (user.equals(username) && pass.equals(password)) {
                    return new User(username, password, userId);
                }
                line = in.readLine();
            }
            return null;
        }
    }

    //overload method to allow users to log in with unique passkey
    public static User login(String passkey) throws IOException {
        try (BufferedReader in = new BufferedReader(new FileReader("Reservations/users.txt"))) {
            String line = in.readLine();
            while (line != null) {
                String user = line.split(",")[0];
                String pass = line.split(",")[1];
                String uniquePasskey = line.split(",")[2];
                if (uniquePasskey.equals(passkey)) {
                    return new User(user, pass, uniquePasskey);
                }
                line = in.readLine();
            }
            return null;
        }
    }

    public static int deleteUser(String username, String password) throws IOException {
        int success = 0;

        try {
            BufferedReader br = new BufferedReader(new FileReader("Reservations/users.txt"));
            String line = br.readLine();
            String newUsers = "";

            while (line != null) {
                String user = line.split(",")[0];
                String pass = line.split(",")[1];
                if (!username.equals(user)) {
                    newUsers += line + "\n";

                }
                else if (!password.equals(pass)) {
                    return 2;
                } else success = 1;
                line = br.readLine();
            }
            br.close();
            PrintWriter pw = new PrintWriter("Reservations/users.txt");
            pw.write(newUsers);
            pw.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return success;
    }

    public String toString() {
        return String.format("Current User: %s", username);
    }
}

