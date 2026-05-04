import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class UserManager {
    private static final String FILE_PATH = "users.txt";

    private Map<String, User> loadUsers() {
        Map<String, User> users = new HashMap<>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                String userName = parts[0];
                String password = parts[1];
                User user = new User(userName, password);
                users.put(userName, user);
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users;
    }

    public boolean authenticateUser(String userName, String password) {
        Map<String, User> users = loadUsers();
        User user = users.get(userName);
        return user != null && user.getPassword().equals(password);
    }
}
