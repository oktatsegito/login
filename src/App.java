
public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Start...");

        System.out.println(Digest.generate("titok"));

        // UserManager userManager = new UserManager();

        // if (userManager.authenticateUser("mari", "titok")) {
        //     System.out.println("Sikeres bejelentkezés");
        //     UserSession.login("admin");
        //     Storage.writeContent(Storage.readContent());
        // }else {
        //     System.out.println("Sikertelen bejelentkezés");
        // }
    }
}
