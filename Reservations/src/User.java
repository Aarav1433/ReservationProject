import java.io.*;

public class User {
    private String username;
    private String password;

    public User(String username, String password) throws IOException {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public static int addUser(String username, String password) throws IOException {
        if (!userExists(username)) {
            PrintWriter pw = new PrintWriter(new FileWriter("Reservations/users.txt", true));
            pw.write(username + "," + password + "\n");
            pw.close();
            return 1;
        }
        return 0;
    }

    public static boolean userExists(String username) throws IOException {
        try (DataInputStream in = new DataInputStream(new FileInputStream("Reservations/users.txt"))) {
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

    public void printUsers() throws IOException {
        try (DataInputStream in = new DataInputStream(new FileInputStream("Reservations/users.txt"))) {
            String[] userDetails = in.readLine().split(",");
            while (userDetails != null) {
                System.out.printf("Username: %s, Password: %s, reservations: N/A\n", userDetails[0], userDetails[1]);
                userDetails = in.readLine().split(",");
            }
        }

    }

    public static User login(String username, String password) throws IOException {
        try (DataInputStream in = new DataInputStream(new FileInputStream("Reservations/users.txt"))) {
            String line = in.readLine();
            while (line != null) {
                String user = line.split(",")[0];
                String pass = line.split(",")[1];
                if (user.equals(username) && pass.equals(password)) {
                    return new User(username, password);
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

