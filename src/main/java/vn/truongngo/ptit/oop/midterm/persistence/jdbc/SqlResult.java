package vn.truongngo.ptit.oop.midterm.persistence.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SqlResult implements AutoCloseable {

    private final Connection connection;
    private final PreparedStatement statement;
    private final ResultSet resultSet;

    public SqlResult(Connection connection, PreparedStatement statement, ResultSet resultSet) {
        this.connection = connection;
        this.statement = statement;
        this.resultSet = resultSet;
    }

    public ResultSet getResultSet() {
        return resultSet;
    }

    @Override
    public void close() {
        try {
            if (resultSet != null) resultSet.close();
        } catch (SQLException ignored) {}
        try {
            if (statement != null) statement.close();
        } catch (SQLException ignored) {}
        if (connection != null) {
            ConnectionPool.getInstance().release(connection);
        }
    }
}
