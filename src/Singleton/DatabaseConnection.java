package Singleton;

public class DatabaseConnection     {

    public static DatabaseConnection instance;

    public DatabaseConnection() {
    }

    public static  DatabaseConnection getInstance(){
        if(instance == null){
            synchronized (DatabaseConnection.class){
                if (instance == null){
                    instance= new DatabaseConnection();
                }
            }
        }
        return instance;
    }
}
