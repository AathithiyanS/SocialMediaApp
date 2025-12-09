package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.User;

public class UserDAO {


	public boolean createUser(User user) {
		String query = "INSERT INTO user (username, password, name, age, bio, isPrivate, email) VALUES (?,?,?,?,?,?,?)";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, user.getUsername());
			ps.setString(2, user.getPassword());
			ps.setString(3, user.getName());
			ps.setInt(4, user.getAge());
			ps.setString(5, user.getBio());
			ps.setBoolean(6, user.getIsPrivate());
			ps.setString(7, user.getEmail());

			int rows = ps.executeUpdate();
			if (rows > 0) {
				ResultSet rs = ps.getGeneratedKeys();
				if (rs.next()) {
					user.setUserId(rs.getLong(1));
				}
				return true;
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		
		return false;
	}
	
	public boolean userExists(String username) {
		String query = "SELECT username FROM user WHERE username = ? LIMIT 1";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query);) { 
			ps.setString(1, username);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next();
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return false;
	}

	public User getUserByName(String username) {
		User user = null;
		String query = "SELECT * FROM user WHERE username=?";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query);) {
			ps.setString(1, username);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					user = new User(rs.getLong(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getInt(5),
							rs.getString(6), rs.getString(7), rs.getBoolean(8));
				}
			}

		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}

		return user;
	}
	
	public User getUserById(long userId) {
		User user = null;
		String query = "SELECT * FROM user WHERE userId=?";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query);) {
			ps.setLong(1, userId);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					user = new User(rs.getLong(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getInt(5),
							rs.getString(6), rs.getString(7), rs.getBoolean(8));
				}
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		
		return user;
	}
	
	public String getUsername(long userId) {
		String query = "SELECT username FROM user WHERE userId=?";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query);) {
			ps.setLong(1, userId);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return rs.getString(1);
				}
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		
		return null;
	}

	public List<User> getAllUsers() {
		List<User> allUsers =new  ArrayList<>();
		try (Connection connection = utils.DBConnection.getConnection();) {
			String query = "SELECT userId,username,name FROM user";
			PreparedStatement ps = connection.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				User user=new User(rs.getLong(1),rs.getString(2),rs.getString(3));
				allUsers.add(user);
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		
		return allUsers;
	}

	public boolean updateUsername(long userId, String newUsername) {
		String query = "UPDATE user SET username = ? WHERE userId = ?";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {

			ps.setString(1, newUsername);
			ps.setLong(2, userId);
			int rowsUpdated = ps.executeUpdate();

			if (rowsUpdated > 0) {
				return true;
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return false;
	}

	public boolean updatePassword(long userId, String newPassword) {
		String query = "UPDATE user SET password = ? WHERE userId = ?";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {
			ps.setString(1, newPassword);
			ps.setLong(2, userId);
			int rowsUpdated = ps.executeUpdate();

			if (rowsUpdated > 0) {
				return true;
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		
		return false;
	}

	public boolean updateName(long userId, String newName) {
		String query = "UPDATE user SET name = ? WHERE userId= ?";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {

			ps.setString(1, newName);
			ps.setLong(2, userId);
			int rowsUpdated = ps.executeUpdate();

			if (rowsUpdated > 0) {
				return true;
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return false;
	}

	public boolean updateAge(long userId, int newAge) {
		String query = "UPDATE user SET age = ? WHERE userId = ?";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {

			ps.setInt(1, newAge);
			ps.setLong(2, userId);
			int rowsUpdated = ps.executeUpdate();

			if (rowsUpdated > 0) {
				return true;
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return false;
	}

	public boolean updateEmail(long userId, String newEmail) {
		String query = "UPDATE user SET email = ? WHERE userId = ?";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {

			ps.setString(1, newEmail);
			ps.setLong(2, userId);
			int rowsUpdated = ps.executeUpdate();

			if (rowsUpdated > 0) {
				return true;
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return false;
	}

	public boolean updateBio(long userId, String newBio) {
		String query = "UPDATE user SET bio = ? WHERE userId = ?";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {

			ps.setString(1, newBio);
			ps.setLong(2, userId);
			int rowsUpdated = ps.executeUpdate();

			if (rowsUpdated > 0) {
				return true;
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		
		return false;
	}

	public boolean deleteUser(long userId) {
		String query = "DELETE from User where userId = ?";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {
			ps.setLong(1, userId);
			int rowsUpdated = ps.executeUpdate();

			if (rowsUpdated > 0) {
				return true;
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return false;
	}

}
