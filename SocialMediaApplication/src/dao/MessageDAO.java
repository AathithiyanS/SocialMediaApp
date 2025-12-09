package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import model.Message;
import utils.DBConnection;

public class MessageDAO {
	
	public void newMessage(Message message) {
		
		String query = "INSERT INTO message (senderId, receiverId, content) VALUES (?, ?, ?)";
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
			ps.setLong(1, message.getSenderId());
			ps.setLong(2, message.getReceiverId());
			ps.setString(3, message.getContent());
			ps.executeUpdate();
			
			ResultSet rs = ps.getGeneratedKeys();
			if (rs.next()) {
				long messageId = rs.getLong(1);
				String query2 = "SELECT timestamp FROM message WHERE messageId = ?";
				try (PreparedStatement ps2 = connection.prepareStatement(query2)) {
					ps2.setLong(1, messageId);
					ResultSet rs2 = ps2.executeQuery();
					if (rs2.next()) {
						message.setTimestamp(rs2.getTimestamp("timestamp").toLocalDateTime());
					}
				}
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
	}

	public boolean chatExists(long userId, long receiverId) {
		String query = "SELECT 1 FROM message WHERE " + "(senderId=? AND receiverId=?) OR "
				+ "(senderId=? AND receiverId=?) LIMIT 1";
		try (Connection conn = utils.DBConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(query)) {
			ps.setLong(1, userId);
			ps.setLong(2, receiverId);
			ps.setLong(3, receiverId);
			ps.setLong(4, userId);
 
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next();				
			}
		} catch (Exception e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return false;
	}

	public List<Long> getChatList(long userId) {
		
		List<Long> chatList = new ArrayList<>();
		String query = "SELECT chatUserId FROM ( SELECT DISTINCT "
				+ "CASE WHEN senderId = ? THEN receiverId ELSE senderId END AS chatUserId, "
				+ "MAX(timestamp) AS lastMsgTime " + "    FROM message "
				+ "WHERE senderId = ? OR receiverId = ? " + "    GROUP BY chatUserId " + ") AS c "
				+ "ORDER BY lastMsgTime DESC";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {
			ps.setLong(1, userId);
			ps.setLong(2, userId);
			ps.setLong(3, userId);

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					long chatUserId = rs.getLong("chatUserId");
					chatList.add(chatUserId);
				}
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return chatList;
	}

	public void deleteChat(long senderId, long receiverId) {
		
		String query = "DELETE FROM message WHERE (senderId = ? AND receiverId = ?) "
				+ "OR (receiverId = ? AND senderId = ?)";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {
			ps.setLong(1, senderId);
			ps.setLong(2, receiverId);
			ps.setLong(3, receiverId);
			ps.setLong(4, senderId);
			ps.executeUpdate();

		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
	}

	public Message getMessageById(long messageId) {

		String query = "SELECT * FROM message WHERE messageId = ?";
		Message message = null;
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {

			ps.setLong(1, messageId);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					message = new Message(rs.getLong("messageId"), rs.getLong("senderId"), rs.getLong("receiverId"),
							rs.getString("content"), rs.getTimestamp("timestamp").toLocalDateTime());
				}
			}
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		
		return message;
	}

	public List<Message> getMessages(long senderId, long receiverId) {
	    List<Message> messages = new ArrayList<>();
	    String query = "SELECT * FROM message WHERE (senderId = ? AND receiverId = ?) "
	                 + "OR (senderId = ? AND receiverId = ?) ORDER BY timestamp ASC";

	    try (Connection connection = utils.DBConnection.getConnection();
	         PreparedStatement ps = connection.prepareStatement(query)) {
	        ps.setLong(1, senderId);
	        ps.setLong(2, receiverId);
	        ps.setLong(3, receiverId);  
	        ps.setLong(4, senderId);

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                long msgId = rs.getLong("messageId");
	                long sId = rs.getLong("senderId");
	                long rId = rs.getLong("receiverId");
	                String content = rs.getString("content");
	                LocalDateTime timestamp = rs.getTimestamp("timestamp").toLocalDateTime();
	                
	                Message message = new Message(sId, rId, content);
	                message.setMessageId(msgId);
	                message.setTimestamp(timestamp);
	                messages.add(message);
	            }
	        }
	    } catch (SQLException e) {
	        System.out.println("DB Error: " + e.getMessage());
	    }

	    return messages;
	}


	public void updateMessage(long messageId, String newContent) {
		
		String query = "UPDATE message SET content = ? WHERE messageId = ?";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {
			ps.setString(1, newContent);
			ps.setLong(2, messageId);
			ps.executeUpdate();
		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
	}

	public void deleteMessage(long messageId) {
		
		String query = "DELETE FROM message WHERE messageId = ?";
		try (Connection connection = utils.DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {

			ps.setLong(1, messageId);
			ps.executeUpdate();

		} catch (SQLException e) {
			System.out.println("DB Error: " + e.getMessage());
		}
	}
}
