package model;

import java.time.LocalDateTime;

public class Block {

    private long blockId;
    private long blockerId;   
    private long blockedId; 
    private LocalDateTime timestamp;
    
    public Block(long blockerId, long blockedId) {
		this.blockerId = blockerId;
		this.blockedId = blockedId;
	}
    
	public Block(long blockId, long blockerId, long blockedId, LocalDateTime createdAt) {
        this.blockId = blockId;
        this.blockerId = blockerId;
        this.blockedId = blockedId;
        this.timestamp = createdAt;
    }

    public long getBlockId() {
        return blockId;
    }

    public void setBlockId(long blockId) {
        this.blockId = blockId;
    }

    public long getBlockerId() {
        return blockerId;
    }

    public void setBlockerId(long blockerId) {
        this.blockerId = blockerId;
    }

    public long getBlockedId() {
        return blockedId;
    }

    public void setBlockedId(long blockedId) {
        this.blockedId = blockedId;
    }

    public LocalDateTime getCreatedAt() {
        return timestamp;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.timestamp = createdAt;
    }

    @Override
    public String toString() {
        return "Block{" +
                "blockId=" + blockId +
                ", blockerId=" + blockerId +
                ", blockedId=" + blockedId +
                ", createdAt=" + timestamp +
                '}';
    }
}
