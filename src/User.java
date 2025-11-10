import java.io.*;
import java.util.UUID;

public class User implements UserInterface {
    private String username;
    private String password;
    private String uniquePasskey;

    private User(String username, String password, String uniquePasskey) throws IOException {
        this.username = username;
        this.password = password;
        this.uniquePasskey = uniquePasskey;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUniquePasskey() {
        return uniquePasskey;
    }

    public static User addUser(String username, String password, String fileName) throws IOException {
        // Null or empty username
        if (username == null || username.isEmpty()) {
            System.out.println("Error: Username cannot be null or empty");
            return null;
        }
        
        // Null or empty password
        if (password == null || password.isEmpty()) {
            System.out.println("Error: Password cannot be null or empty");
            return null;
        }
        
        // Username contains comma (breaks CSV format)
        if (username.contains(",") || password.contains(",")) {
            System.out.println("Error: Username and password cannot contain commas");
            return null;
        }
        
        if (!userExists(username, fileName)) {
            PrintWriter pw = new PrintWriter(new FileWriter(fileName, true));
            //generate a unique id for every account added
            //will be used to allow users to log in a separate way if they forget user/pass
            UUID uuid = UUID.randomUUID();
            pw.write(username + "," + password + "," + uuid.toString() + "\n");
            pw.close();
            return new User(username, password, uuid.toString());
        }
        return null;
    }

    public static boolean userExists(String username, String fileName) throws IOException {
        // EDGE CASE: File doesn't exist yet
        File file = new File(fileName);
        if (!file.exists()) {
            return false;
        }
        
        try (BufferedReader in = new BufferedReader(new FileReader(fileName))) {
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
    
    public static void printUserInfo(String fileName) throws IOException {
        try (BufferedReader in = new BufferedReader(new FileReader(fileName))) {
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
    
    public static User login(String username, String password, String fileName) throws IOException {
        // Null inputs
        if (username == null || password == null) {
            System.out.println("Error: Username and password cannot be null");
            return null;
        }
    
        try (BufferedReader in = new BufferedReader(new FileReader(fileName))) {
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
    
    public static User login(String passkey, String fileName) throws IOException {
        // Null inputs
        if (passkey == null) {
            System.out.println("Error: Passkey cannot be null");
            return null;
        }
        
        try (BufferedReader in = new BufferedReader(new FileReader(fileName))) {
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
    
    public static int deleteUser(String username, String password, String fileName) throws IOException {
        int success = 0;

        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line = br.readLine();
            String newUsers = "";

            while (line != null) {
                String user = line.split(",")[0];
                String pass = line.split(",")[1];
                if (username == null || !username.equals(user)) {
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
            PrintWriter pw = new PrintWriter(fileName);
            pw.write(newUsers);
            pw.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return success;
    }

    @Override
    public String toString() {
        return String.format("Current User: %s%nPassword: %s%nPasskey: %s", username, password, uniquePasskey);
    }
}

