public class UserSession {
    private static UserSession instance;
    private String userName;

    private UserSession(String userName) {
        this.userName = userName;
    }

    public static void login(String userName) {
        instance = new UserSession(userName);
    }

    public static void logout() {
        instance = null;
    }

    public static UserSession getInstance() {
        return instance;
    }

    public String getUserName() {
        return userName;
    }
}
