package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.Comment;

public class CommentDAO {

	public boolean createComment(Comment comment) {
		String query = "INSERT INTO comment (postId,userId,content) values(?,?,?)";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
			ps.setLong(1, comment.getPostId());
			ps.setLong(2, comment.getUserId());
			ps.setString(3, comment.getContent());
			int rows = ps.executeUpdate();
			if (rows > 0) {
				ResultSet rs = ps.getGeneratedKeys();
				if (rs.next()) {
					long id = rs.getLong(1);
					comment.setCommentId(id);
				}

				String query2 = "SELECT timestamp FROM comment WHERE commentId = ?";
				try (PreparedStatement ps2 = connection.prepareStatement(query2)) {
					ps2.setLong(1, comment.getCommentId());
					ResultSet rs2 = ps2.executeQuery();
					if (rs2.next()) {
						comment.setTimestamp(rs2.getTimestamp("timestamp").toLocalDateTime());
						return true;
					}
				}

			}
		} catch (SQLException e) {
			System.out.println("DB Error : " + e.getMessage());
		}
		return false;
	}

	public List<Comment> getAllComments(long postId) {
		List<Comment> comments = new ArrayList<>();
		String query = "SELECT * FROM comment WHERE postId=?";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query);) {
			ps.setLong(1, postId);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					Comment comment = new Comment(rs.getLong(1), rs.getLong(2), rs.getLong(3), rs.getString(4),
							rs.getTimestamp(5).toLocalDateTime());
					comments.add(comment);
				}
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}

		return comments;
	}

	public Comment getComment(long commentId) {
		Comment comment = null;
		String query = "SELECT * FROM comment WHERE commentId=?";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query);) {

			ps.setLong(1, commentId);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					comment = new Comment(rs.getLong(1), rs.getLong(2), rs.getLong(3), rs.getString(4),
							rs.getTimestamp(5).toLocalDateTime());
				}
			}

		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}

		return comment;
	}

	public boolean updateComment(long commentId, String newContent) {
		String query = "UPDATE COMMENT SET CONTENT=? WHERE commentId=?";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {
			ps.setString(1, newContent);
			ps.setLong(2, commentId);
			int rows = ps.executeUpdate();

			if (rows > 0) {
				return true;
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return false;
	}

	public boolean deleteComment(long commentId) {
		String query = "DELETE FROM COMMENT WHERE commentId=?";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {
			ps.setLong(1, commentId);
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
