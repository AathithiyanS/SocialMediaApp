package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import model.Post;
import utils.DBConnection;

public class PostDAO {
	public boolean createPost(Post post) {
		String query = "INSERT INTO post (postId,userId,content) values(?,?,?)";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
			ps.setLong(1, post.getPostId());
			ps.setLong(2, post.getUserId());
			ps.setString(3, post.getContent());
			int rows = ps.executeUpdate();

			if (rows > 0) {
				ResultSet rs = ps.getGeneratedKeys();
				if (rs.next()) {
					post.setPostId(rs.getLong(1));
				}
				return true;
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return false;
	}

	public boolean postExists(long postId) {
		String sql = "SELECT * FROM post WHERE postId = ? LIMIT 1";

		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(sql);) {
			ps.setLong(1, postId);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next();
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}

		return false;
	}

	public Post getPost(long postId) {
		Post post = null;
		String query = "SELECT * FROM post WHERE postId = ? ";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query);) {
			ps.setLong(1, postId);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					post = new Post(rs.getLong(1), rs.getLong(2), rs.getString(3),
							rs.getTimestamp(4).toLocalDateTime());
				}
			}

		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}

		return post;
	}

	public List<Post> getUserPosts(long userId) {
		List<Post> posts = new ArrayList<>();
		String query = "SELECT * FROM post WHERE userId=?";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query);) {
			ps.setLong(1, userId);

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					Post post = new Post(rs.getLong(1), rs.getLong(2), rs.getString(3),
							rs.getTimestamp(4).toLocalDateTime());
					posts.add(post);
				}
			}

		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}

		return posts;
	}

	public List<Post> getAllPublicPosts() {
		List<Post> posts = new ArrayList<>();
		String query = "SELECT p.postId, p.userId, p.content, p.timestamp "
				+ "FROM post p JOIN user u ON p.userId = u.userId WHERE u.isPrivate = 0 ORDER BY p.timestamp DESC";

		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				Post post = new Post(rs.getLong("postId"), rs.getLong("userId"), rs.getString("content"),
						rs.getTimestamp("timestamp").toLocalDateTime());
				posts.add(post);
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return posts;
	}

	public List<Post> getFollowingUsersPosts(long userId) {

		List<Post> posts = new ArrayList<>();
		String query = "SELECT p.postId, p.userId, p.content, p.timestamp"
				+ " FROM post p JOIN follow f ON p.userId = f.followingId "
				+ "WHERE f.followerId = ? ORDER BY p.timestamp DESC";
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {
			ps.setLong(1, userId);

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					long postId = rs.getLong("postId");
					long ownerId = rs.getLong("userId");
					String content = rs.getString("content");
					LocalDateTime time = rs.getTimestamp("timestamp").toLocalDateTime();
					posts.add(new Post(postId, ownerId, content, time));
				}
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return posts;
	}

	public List<Post> getAllPosts() {
		List<Post> posts = new ArrayList<>();
		String query = "SELECT * FROM post";

		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query);) {
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					Post post = new Post(rs.getLong(1), rs.getLong(2), rs.getString(3),
							rs.getTimestamp(4).toLocalDateTime());
					posts.add(post);
				}
			}

		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return posts;
	}

	public boolean updatePost(long postId, String newContent) {
		String query = "UPDATE POST SET CONTENT=? WHERE postId=?";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {
			ps.setString(1, newContent);
			ps.setLong(2, postId);
			int rows = ps.executeUpdate();

			if (rows > 0) {
				return true;
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return false;
	}

	public boolean deletePost(long postId) {
		String query = "DELETE FROM POST WHERE postId=?";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {
			ps.setLong(1, postId);
			int rows = ps.executeUpdate();

			if (rows > 0) {
				return true;
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return false;
	}

}
