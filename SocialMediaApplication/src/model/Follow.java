package model;

import java.time.LocalDateTime;

public class Follow {
	private long followId;
	private long followerId;
	private long followingId;
	private boolean requestAccepted;
	private LocalDateTime createdAt;

	public Follow(long followerId, long followingId,boolean requestAccepted) {
		this.followerId = followerId;
		this.followingId = followingId;
		this.requestAccepted=requestAccepted;
	}

	public Follow(long followId, long followerId, long followingId, boolean requestAccepted, LocalDateTime createdAt) {
	
		this.followId = followId;
		this.followerId = followerId;
		this.followingId = followingId;
		this.requestAccepted = requestAccepted;
		this.createdAt = createdAt;
	}

	public long getFollowId() {
		return followId;
	}

	public void setFollowId(long followId) {
		this.followId = followId;
	}

	public long getFollowerId() {
		return followerId;
	}

	public void setFollowerId(long followerId) {
		this.followerId = followerId;
	}

	public long getFollowingId() {
		return followingId;
	}

	public void setFollowingId(long followingId) {
		this.followingId = followingId;
	}

	public boolean isRequestAccepted() {
		return requestAccepted;
	}

	public void setRequestAccepted(boolean requestAccepted) {
		this.requestAccepted = requestAccepted;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	

}
