package DesignPatterns.Structural.Proxy2;

interface Database {
    void executeQuery(String type, String role);
}

// Real subject
class RealDatabase implements Database {
    public void executeQuery(String type, String role) {
        System.out.println("\nExecuting query of type: " + type + " performed by user with role: " + role);
    }
}

// Proxy - role check
class DatabaseProxy implements Database {
    private final Database realDB = new RealDatabase();

    public void executeQuery(String type, String role) {
        if (role == "USER" && (type == "PUT" || type == "POST" || type == "DELETE")) {
            System.out.println("\nUser with role USER can't perform POST, PUT, DELETE queries");
            return;
        }
        realDB.executeQuery(type, role);
    }
}

public class DatabaseExecutorDemo {
    public static void main(String[] args) {
        Database db = new DatabaseProxy();
        db.executeQuery("GET", "USER");
        db.executeQuery("PUT", "USER");
        db.executeQuery("PUT", "ADMIN");
    }
}
