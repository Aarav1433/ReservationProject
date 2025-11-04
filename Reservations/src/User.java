import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

public class User {
    private String username;
    private String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }
    public String getPassword() {
        return password;
    }

    public int deleteUser(String username) throws IOException {
        int success = 0;

        try {
            BufferedReader br = new BufferedReader(new FileReader("Reservations/users.txt"));
            String line = br.readLine();
            String newUsers = "";

            while (line != null) {
                String user = line.split(",")[0];
                if (!username.equals(user)) {
                    newUsers += line + "\n";

                }
                else success = 1;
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

}
