package dao;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import model.Follow;
import utils.DBConnection;

public class FollowDAO {

	public boolean createFollow(Follow follow) {
		String query = "INSERT INTO follow (followerId, followingId, requestAccepted) VALUES (?, ?, ?)";
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {

			ps.setLong(1, follow.getFollowerId());
			ps.setLong(2, follow.getFollowingId());
			ps.setBoolean(3, follow.isRequestAccepted());

			return ps.executeUpdate() > 0;

		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return false;
	}

	public boolean acceptFollowRequest(long followerId, long followingId) {
		
		String query = "UPDATE follow SET requestAccepted = 1 WHERE followerId = ? AND followingId = ?";
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {
			ps.setLong(1, followerId);
			ps.setLong(2, followingId);
			return ps.executeUpdate() > 0;

		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return false;
	}

	public boolean removeFollow(long followerId, long followingId) {
		String query = "DELETE FROM follow WHERE followerId = ? AND followingId = ?";
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {
			ps.setLong(1, followerId);
			ps.setLong(2, followingId);

			return ps.executeUpdate() > 0;

		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return false;
	}

	public boolean isFollowing(long followerId, long followingId) {
		
		String query = "SELECT followId FROM follow WHERE followerId = ? AND followingId = ? AND requestAccepted = 1";
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {
			ps.setLong(1, followerId);
			ps.setLong(2, followingId);

			try (ResultSet rs = ps.executeQuery()) {
				return rs.next();
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return false;
	}

	public boolean isFollowRequestPending(long followerId, long followingId) {
		
		String query = "SELECT followId FROM follow WHERE followerId = ? AND followingId = ? AND requestAccepted = 0";
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {

			ps.setLong(1, followerId);
			ps.setLong(2, followingId);

			try (ResultSet rs = ps.executeQuery()) {
				return rs.next();
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return false;
	}

	public List<Follow> getFollowers(long userId) {
		
		List<Follow> followers = new ArrayList<>();
		String query = "SELECT * FROM follow WHERE followingId = ? AND requestAccepted = 1 ORDER BY created_at DESC";
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {
			ps.setLong(1, userId);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					long followId = rs.getLong("followId");
					long followerId = rs.getLong("followerId");
					long followingId = rs.getLong("followingId");
					boolean requestAccepted = rs.getBoolean("requestAccepted");
					Timestamp timestamp = rs.getTimestamp("created_at");
					LocalDateTime createdAt = timestamp != null ? timestamp.toLocalDateTime() : null;
					
					followers.add(new Follow(followId, followerId, followingId, requestAccepted, createdAt));
				}
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return followers;
	}

	public List<Follow> getFollowing(long userId) {
		
		List<Follow> following = new ArrayList<>();
		String query = "SELECT * FROM follow WHERE followerId = ? AND requestAccepted = 1 ORDER BY created_at DESC";
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {
			ps.setLong(1, userId);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					long followId = rs.getLong("followId");
					long followerId = rs.getLong("followerId");
					long followingId = rs.getLong("followingId");
					boolean requestAccepted = rs.getBoolean("requestAccepted");
					Timestamp timestamp = rs.getTimestamp("created_at");
					LocalDateTime createdAt = timestamp != null ? timestamp.toLocalDateTime() : null;

					following.add(new Follow(followId, followerId, followingId, requestAccepted, createdAt));
				}
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return following;
	}

	public List<Follow> getPendingRequests(long userId) {
		List<Follow> requests = new ArrayList<>();
		String query = "SELECT * FROM follow WHERE followingId = ? AND requestAccepted = 0 ORDER BY created_at ASC";

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {
			ps.setLong(1, userId);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					long followId = rs.getLong("followId");
					long followerId = rs.getLong("followerId");
					long followingId = rs.getLong("followingId");
					boolean requestAccepted = rs.getBoolean("requestAccepted");
					Timestamp timestamp = rs.getTimestamp("created_at");
					LocalDateTime createdAt = timestamp != null ? timestamp.toLocalDateTime() : null;

					requests.add(new Follow(followId, followerId, followingId, requestAccepted, createdAt));
				}
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return requests;
	}

}
