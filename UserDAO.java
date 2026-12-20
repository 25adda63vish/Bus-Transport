package BusTransport;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    // REGISTER USER
    public boolean register(User u) {

        String sql = "INSERT INTO bus_users "
                   + "(username, password, email) "
                   + "VALUES (?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getEmail());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            if ("23000".equals(e.getSQLState())
                    || e.getErrorCode() == 1062
                    || e.getErrorCode() == 1) {
                return false;
            }

            e.printStackTrace();
            throw new RuntimeException("Database connection error", e);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Database connection error", e);
        }
    }

    // LOGIN USER
    public boolean login(String username, String password) {

        String sql = "SELECT * FROM bus_users "
                   + "WHERE username = ? AND password = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Database connection error", e);
        }
    }

    // GET ALL REGISTERED USERS
    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();

        String sql = "SELECT id, username, email, created_at "
                   + "FROM bus_users";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                User u = new User();

                u.setUsername(rs.getString("username"));
                u.setEmail(rs.getString("email"));

                users.add(u);
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Database connection error", e);
        }

        return users;
    }
}