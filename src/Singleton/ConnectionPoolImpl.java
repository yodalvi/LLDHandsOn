package Singleton;
//package com.assignment.question;
import java.util.LinkedList;
import java.util.Queue;


    public class ConnectionPoolImpl implements ConnectionPool {
        private static ConnectionPoolImpl instance = null;
        private final int maxConnections;
        private Queue<DBConnection> dbqueue;

        private ConnectionPoolImpl(int maxConnections){
            this.maxConnections = maxConnections;
            this.dbqueue = new LinkedList<>();
            initializePool();
        }

        public static ConnectionPoolImpl getInstance(int maxConnections){
            if( instance == null){
                synchronized(ConnectionPoolImpl.class){
                    if(instance == null){
                        instance = new ConnectionPoolImpl(maxConnections);
                    }
                }
            }
            return instance;
        }

        public static void resetInstance(){
            instance = null;
        }
        @Override
        public void initializePool() {
            for(int i=0; i< maxConnections;i++){
                dbqueue.add(new DBConnection());
            }
        }

        @Override
        public DBConnection getConnection() {
            //return null;
            return dbqueue.poll();
        }

        @Override
        public void releaseConnection(DBConnection connection) {
            dbqueue.add(connection);
        }

        @Override
        public int getAvailableConnectionsCount() {
            // return 0;
            return dbqueue.size();
        }

        @Override
        public int getTotalConnectionsCount() {
            //return 0;
            return this.maxConnections;
        }

}
