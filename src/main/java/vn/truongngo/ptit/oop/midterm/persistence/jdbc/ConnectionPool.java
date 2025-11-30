package vn.truongngo.ptit.oop.midterm.persistence.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.Queue;

public class ConnectionPool {

    private static final int MAX_POOL_SIZE = 10;

    private final Queue<Connection> pool = new LinkedList<>();

    private static ConnectionPool instance;

    private ConnectionPool() {
        try {
            for (int i = 0; i < MAX_POOL_SIZE; i++) {
                pool.add(createConnection());
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Cannot create connection pool", e);
        }
    }

    public static synchronized ConnectionPool getInstance() {
        if (instance == null) instance = new ConnectionPool();
        return instance;
    }

    private Connection createConnection() throws SQLException {
        return DriverManager.getConnection(
                DatabaseConfig.DATABASE_URL,
                DatabaseConfig.USERNAME,
                DatabaseConfig.PASSWORD
        );
    }

    public synchronized Connection borrow() throws SQLException {
        return pool.isEmpty() ? createConnection() : pool.poll();
    }

    public synchronized void release(Connection con) {
        if (pool.size() < MAX_POOL_SIZE) {
            pool.offer(con);
        } else {
            try {
                con.close();
            } catch (SQLException ignored) {}
        }
    }

}
