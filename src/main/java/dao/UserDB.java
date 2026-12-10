package dao;

import dto.User;
import util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDB {
    public static int insert(User user){
        ConnectionPool pool = ConnectionPool.getInstance();
        Connection connection = pool.getConnection();
        PreparedStatement ps = null;

        String query = "INSERT INTO \"user\" (email, firstname, lastname) VALUES (?, ?, ?)";
        try{
            ps = connection.prepareStatement(query);
            ps.setString(1, user.getEmail());
            ps.setString(2, user.getFirstName());
            ps.setString(3, user.getLastName());
            return ps.executeUpdate();
        }
        catch(SQLException e) {
            System.out.println(e);
            return 0;
        }
        finally {
            DBUtil.closePrepareStatement(ps);
            pool.freeConnection(connection);
        }
    }

    public static boolean existEmail(String email) {
        ConnectionPool pool = ConnectionPool.getInstance();
        Connection conn = pool.getConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT * FROM \"user\"" + "Where email = ?";
        try {
            ps = conn.prepareStatement(query);
            ps.setString(1, email);
            rs = ps.executeQuery();
            return rs.next();
        }
        catch(SQLException e) {
            System.out.println(e);
            return false;
        }
        finally {
            DBUtil.closeResultSet(rs);
            DBUtil.closePrepareStatement(ps);
            pool.freeConnection(conn);
        }
    }

    public static int update(User user) {
        ConnectionPool pool = ConnectionPool.getInstance();
        Connection conn = pool.getConnection();
        PreparedStatement ps = null;

        String query = "UPDATE \"user\" SET " +
                "FirstName = ?" +
                "LastName = ?" +
                "WHERE Email = ?";

        try {
            ps = conn.prepareStatement(query);
            ps.setString(1, user.getFirstName());
            ps.setString(2, user.getLastName());
            ps.setString(3, user.getEmail());
            return ps.executeUpdate();
        }
        catch (SQLException e) {
            System.out.println(e);
            return 0;
        }
        finally {
            DBUtil.closePrepareStatement(ps);
            pool.freeConnection(conn);
        }
    }

    public static int delete(User user) {
        ConnectionPool pool = ConnectionPool.getInstance();
        Connection conn = pool.getConnection();
        PreparedStatement ps = null;

        String query = "DELETE \"user\" FROM \"user\" " + "WHERE Email = ?";

        try {
            ps = conn.prepareStatement(query);
            ps.setString(1, user.getEmail());
            return ps.executeUpdate();
        }
        catch (SQLException e) {
            System.out.println(e);
            return 0;
        }
    }

    public static User selectUser(String email) {
        ConnectionPool pool = ConnectionPool.getInstance();
        Connection conn = pool.getConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT * FROM \"user\" " + "WHERE Email = ?";

        try{
            ps = conn.prepareStatement(query);
            ps.setString(1, email);
            rs = ps.executeQuery();
            User user = null;
            if (rs.next()) {
                user.setEmail(rs.getString("Email"));
                user.setFirstName(rs.getString("FirstName"));
                user.setLastName(rs.getString("LastName"));
            }
            return user;
        }
        catch(SQLException e) {
            System.out.println(e);
            return null;
        }
        finally {
            DBUtil.closePrepareStatement(ps);
            DBUtil.closeResultSet(rs);
            pool.freeConnection(conn);
        }
    }
}

