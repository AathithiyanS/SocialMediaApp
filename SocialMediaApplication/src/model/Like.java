package model;

public class Like {
	long likeId;
	long postId;
	long userId;

	public Like(long likeId, long postId, long userId) {
		this.likeId = likeId;
		this.postId = postId;
		this.userId = userId;
	}

	public long getLikeId() {
		return likeId;
	}

	public void setLikeId(long likeId) {
		this.likeId = likeId;
	}

	public long getPostId() {
		return postId;
	}

	public void setPostId(long postId) {
		this.postId = postId;
	}

	public long getUserId() {
		return userId;
	}

	public void setUserId(long userId) {
		this.userId = userId;
	}

}
