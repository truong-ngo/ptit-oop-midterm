package vn.truongngo.ptit.oop.midterm.persistence.jdbc;

import java.sql.*;

public class JdbcExecutor {

    private static final ConnectionPool pool = ConnectionPool.getInstance();

    @SuppressWarnings("all")
    public static int executeUpdate(String sql, Object... params) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = pool.borrow();
            ps = con.prepareStatement(sql);
            setParams(ps, params);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if (ps != null)
                try { ps.close(); } catch (SQLException ignored) {}
            if (con != null) pool.release(con);
        }
    }

    @SuppressWarnings("all")
    public static SqlResult executeQuery(String sql, Object... params) {
        try {
            Connection con = pool.borrow();
            PreparedStatement ps = con.prepareStatement(sql);
            setParams(ps, params);
            ResultSet rs = ps.executeQuery();
            return new SqlResult(con, ps, rs);
        } catch (SQLException e) {
            throw new RuntimeException("Execute query failed: " + sql, e);
        }
    }


    @SuppressWarnings("all")
    public static Long executeInsertAndGetGeneratedId(String sql, Object... params) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = pool.borrow();
            ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            setParams(ps, params);
            
            int affectedRows = ps.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating user failed, no rows affected.");
            }

            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getLong(1);
                } else {
                    throw new SQLException("Creating user failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if (ps != null)
                try { ps.close(); } catch (SQLException ignored) {}
            if (con != null) pool.release(con);
        }
    }

    private static void setParams(PreparedStatement ps, Object... params) throws SQLException {
        if (params == null) return;
        for (int i = 0; i < params.length; i++) ps.setObject(i + 1, params[i]);
    }
}