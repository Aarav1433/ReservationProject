package src;

import java.io.*;
import java.util.UUID;


public class User {
    private String username;
    private String password;
    private String uniquePasskey;
    private static final File defaultFile = new File("Reservations/users.txt");

    private User(String username, String password, String uniquePasskey) throws IOException {
        this.username = username;
        this.password = password;
        this.uniquePasskey = uniquePasskey;
    }

    public String getUsername() {
        return username;
    }

    public static User addUser(String username, String password) throws IOException {
        return addUser(username, password, defaultFile, true);
    }

    public static User addUser(String username, String password, File fileName, boolean append) throws IOException {
        // Null or empty username
        if (username == null || username.trim().isEmpty()) {
            System.out.println("Error: Username cannot be null or empty");
            return null;
        }
        
        // Null or empty password
        if (password == null || password.trim().isEmpty()) {
            System.out.println("Error: Password cannot be null or empty");
            return null;
        }
        
        // Username contains comma (breaks CSV format)
        if (username.contains(",") || password.contains(",")) {
            System.out.println("Error: Username and password cannot contain commas");
            return null;
        }
        
        if (!userExists(username)) {
            PrintWriter pw = new PrintWriter(new FileWriter(fileName, append));
            //generate a unique id for every account added
            //will be used to allow users to log in a separate way if they forget user/pass
            UUID uuid = UUID.randomUUID();
            pw.write(username + "," + password + "," + uuid.toString() + "\n");
            pw.close();
            System.out.printf("Remember your passkey: %s%n", uuid);
            return new User(username, password, uuid.toString());
        }
        return null;
    }

    public static boolean userExists(String username) throws IOException {
        return userExists(username, defaultFile);
    }

    public static boolean userExists(String username, File file) throws IOException {
        // EDGE CASE: File doesn't exist yet
        if (!file.exists()) {
            return false;
        }
        
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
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

    public static void printUserInfo() throws IOException {
        printUserInfo(defaultFile);
    }
    
    public static void printUserInfo(File file) throws IOException {
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            while (true) {
                String line = in.readLine();
                if (line == null) {
                    break;
                } else {
                    String[] userDetails = line.split(",");
                    System.out.printf("Username: %s%n", userDetails[0]);
                }
            }
        }
    }

    public static User login(String username, String password) throws IOException {
        return login(username, password, defaultFile);
    }
    
    public static User login(String username, String password, File file) throws IOException {
        // Null inputs
        if (username == null || password == null) {
            System.out.println("Error: Username and password cannot be null");
            return null;
        }
    
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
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
        return login(passkey, defaultFile);
    }
    
    public static User login(String passkey, File file) throws IOException {
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            String line = in.readLine();
            while (line != null) {
                String user = line.split(",")[0];
                String pass = line.split(",")[1];
                String key = line.split(",")[2];
                if (key.equals(passkey)) {
                    return new User(user, pass, key);
                }
                line = in.readLine();
            }
            return null;
        }
    }

    
    public static int deleteUser(String username, String password, File file) throws IOException {
        int success = 0;

        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line = br.readLine();
            String newUsers = "";

            while (line != null) {
                String user = line.split(",")[0];
                String pass = line.split(",")[1];
                if (!username.equals(user)) {
                    newUsers += line + "\n";
                } else if (!password.equals(pass)) {
                    success = 2;
                    newUsers += line + "\n";
                } else {
                    success = 1;
                }
                line = br.readLine();
            }
            br.close();
            PrintWriter pw = new PrintWriter(file);
            pw.write(newUsers);
            pw.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return success;
    }

    public String toString() {
        return String.format("Current User: %s%nPassword: %s%nPasskey: %s", username, password, uniquePasskey);
    }
}

