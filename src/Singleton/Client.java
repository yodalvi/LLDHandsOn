package Singleton;

public class Client {
    public static void main(String[] args) {

        DatabaseConnection con1 = DatabaseConnection.getInstance();
        DatabaseConnection con2 = DatabaseConnection.getInstance();
        DatabaseConnection con3 = DatabaseConnection.getInstance();

        System.out.println("DEBUG");
        System.out.println(con1==con2);
        System.out.println(con2 == con3);

    }
}
