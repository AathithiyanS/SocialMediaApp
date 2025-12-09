package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Like;

public class LikeDAO {

	public boolean addLike(long postId, long userId) {
		String query = "INSERT INTO `like` (postId,userId) values(?,?)";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {
			ps.setLong(1, postId);
			ps.setLong(2, userId);
			int rows = ps.executeUpdate();
			if (rows > 0) {
				return true;
			}
		} catch (SQLException e) {
			System.out.println("DB Error : " + e.getMessage());
		}
		return false;
	}

	public boolean removeLike(long postId, long userId) {
		String query = "DELETE FROM `LIKE` WHERE postId=? AND userId=? ";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {
			ps.setLong(1, postId);
			ps.setLong(2, userId);
			int rows = ps.executeUpdate();
			if (rows > 0) {
				return true;
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return false;
	}

	public boolean likedAlready(long postId, long userId) {
		String query = "SELECT 1 FROM `like` WHERE postId = ? AND userId = ? LIMIT 1";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {

			ps.setLong(1, postId);
			ps.setLong(2, userId);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next();
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}

		return false;
	}

	public List<Like> getAllLikes(long postId) {
		List<Like> allLikes = new ArrayList<>();
		String query = "SELECT * FROM `like` WHERE postId = ?";

		try (Connection conn = utils.DBConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(query)) {

			ps.setLong(1, postId);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					Like like = new Like(rs.getLong(1), rs.getLong(2), rs.getLong(3));
					allLikes.add(like);
				}
			}

		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}

		return allLikes;
	}
}
