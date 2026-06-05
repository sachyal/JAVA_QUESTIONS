class DatabaseConnection {
    private String user;
    private String password;

    // Static block: runs once when the class is loaded
    static {
        System.out.println("Static block: Loading database drivers...");
        // Imagine code here like: Class.forName("com.mysql.cj.jdbc.Driver");
    }

    // Instance initializer block: runs before every constructor
    {
        System.out.println("Instance initializer: Setting default credentials...");
        user = "admin";
        password = "admin123";
    }

    // Constructor
    public DatabaseConnection(String user, String password) {
        this.user = user;
        this.password = password;
        System.out.println("Constructor: Custom credentials applied.");
    }

    public void printDetails() {
        System.out.println("User: " + user + ", Password: " + password);
    }
}

public class Question96 {
    public static void main(String[] args) {
        DatabaseConnection db1 = new DatabaseConnection("root", "rootpass");
        db1.printDetails();

        DatabaseConnection db2 = new DatabaseConnection("guest", "guestpass");
        db2.printDetails();
    }
}
