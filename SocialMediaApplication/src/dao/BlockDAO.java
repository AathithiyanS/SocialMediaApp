package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Block;
import utils.DBConnection;

public class BlockDAO {

	public boolean addBlock(Block block) {
		
	    String query = "INSERT INTO blocks (blocker_id, blocked_id) VALUES (?, ?)";
	    try (Connection connection = DBConnection.getConnection();
	         PreparedStatement ps = connection.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS)) {
	        ps.setLong(1, block.getBlockerId());
	        ps.setLong(2, block.getBlockedId());
	        int rows = ps.executeUpdate();
	        if (rows == 0) {
	            return false;
	        }
	        try (ResultSet rs = ps.getGeneratedKeys()) {
	            if (rs.next()) {
	                long blockId = rs.getLong(1);
	                block.setBlockId(blockId);

	                String query2 = "SELECT created_at FROM blocks WHERE block_id = ?";
	                try (PreparedStatement ps2 = connection.prepareStatement(query2)) {
	                    ps2.setLong(1, blockId);
	                    try (ResultSet rs2 = ps2.executeQuery()) {
	                        if (rs2.next()) {
	                            java.time.LocalDateTime createdAt =
	                                    rs2.getObject("created_at", java.time.LocalDateTime.class);
	                            block.setCreatedAt(createdAt);
	                        }
	                    }
	                }
	            }
	        }
	        return true;
	    } catch (Exception e) {
	        System.out.println("DB Error: " + e.getMessage());
	        return false;
	    }
	}

	public boolean removeBlock(long blockerId, long blockedId) {
		String query = "DELETE FROM blocks WHERE blocker_id = ? AND blocked_id = ?";
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {
			ps.setLong(1, blockerId);
			ps.setLong(2, blockedId);

			return ps.executeUpdate() > 0;
		} catch (Exception e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return false;
	}

	public boolean isBlocked(long blockerId, long blockedId) {
		String query = "SELECT block_id FROM blocks WHERE blocker_id = ? AND blocked_id = ?";
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {

			ps.setLong(1, blockerId);
			ps.setLong(2, blockedId);

			try (ResultSet rs = ps.executeQuery()) {
				return rs.next();
			}
		} catch (Exception e) {
			System.out.println("DB Error: " + e.getMessage());
		}
		return false;
	}

	public List<Block> getBlockedUsers(long blockerId) {
		List<Block> blocks = new ArrayList<>();
		String query = "SELECT * FROM blocks WHERE blocker_id = ? ORDER BY created_at DESC";

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(query)) {

			ps.setLong(1, blockerId);

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					long blockId = rs.getLong("block_id");
					long blockedId = rs.getLong("blocked_id");
					java.time.LocalDateTime createdAt = rs.getObject("created_at", java.time.LocalDateTime.class);

					Block block = new Block(blockId, blockerId, blockedId, createdAt);
					blocks.add(block);
				}
			}
		} catch (Exception e) {
			System.out.println("DB Error: " + e.getMessage());
		}

		return blocks;
	}
}
