package Singleton;

public interface ConnectionPool {

    void initializePool();

    DBConnection getConnection();

    void releaseConnection(DBConnection connection);

    int getAvailableConnectionsCount();

    int getTotalConnectionsCount();


}
