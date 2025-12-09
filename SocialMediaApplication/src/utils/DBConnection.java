package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	public static final String url = "jdbc:mysql://localhost:3306/socialmediaapp";
	public static final String username = "root";
	public static final String password = "root";

	public static Connection getConnection() throws SQLException {
		
		Connection connection = DriverManager.getConnection(url, username, password);
		
		if (connection == null) {
			System.out.println("Failed to make connection!");
		}
		
		return connection;
	}
	
	/*
	 * public static void main(String[] args) { try{ Connection connection =
	 * DriverManager.getConnection(url,username,password );
	 * 
	 * Statement statement = connection.createStatement();
	 * 
	 * ResultSet resultSet = statement.executeQuery ("SELECT * FROM ADMIN");
	 * 
	 * while(resultSet.next()) {
	 * System.out.println(resultSet.getString("username")+" "+resultSet.getString(
	 * "password")); }
	 * 
	 * }catch(SQLException e) { e.printStackTrace(); } }
	 */

	
}
