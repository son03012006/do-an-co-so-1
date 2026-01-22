package Login;

import java.sql.*;

public class UserDAO {
	private static final String DB_URL = "jdbc:mysql://localhost:3306/vivubay";
	private static final String DB_USER = "root";
	private static final String DB_PASS = "";

	private static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
	}

	public static boolean isEmailExists(String email) {
		String sql = "SELECT 1 FROM users WHERE email = ?";
		try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, email);
			ResultSet rs = ps.executeQuery();
			return rs.next();
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public static boolean isPasswordCorrect(String email, String password) {
		String sql = "SELECT password FROM users WHERE email = ?";
		try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, email);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				String hashedInput = PasswordUtil.hashPassword(password);
				return rs.getString("password").equals(hashedInput);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	public static void registerUser(String name, String email, String phone, String password) {
		String sql = "INSERT INTO users (name, email, phone, password) VALUES (?, ?, ?, ?)";
		try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, name);
			ps.setString(2, email);
			ps.setString(3, phone);
			ps.setString(4, password);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void updatePassword(String email, String newHashedPassword) {
		String sql = "UPDATE users SET password = ? WHERE email = ?";
		try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, newHashedPassword);
			ps.setString(2, email);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static int getUserIdByEmail(String email) {
		int userId = -1;
		String sql = "SELECT id FROM users WHERE email = ?";
		try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, email);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				userId = rs.getInt("id");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return userId;
	}

	public static String getUserNameByEmail(String email) {
		String sql = "SELECT name FROM users WHERE email = ?";
		try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, email);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				return rs.getString("name");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return "";
	}

}
