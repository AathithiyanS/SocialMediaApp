package model;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Comment {
	// static long id=1;
	private long commentId;
	private long userId;
	private long postId;
	private String content;
	LocalDateTime timestamp;
    
	public Comment( long postId,long userId, String content) {
		// this.commentId=id++;
		this.postId = postId;
		this.userId = userId;
		this.content = content;
		//this.timestamp=LocalDateTime.now();
	}
	public Comment(long commentId,long postId,long userId,  String content,LocalDateTime timestamp) {
		this.commentId=commentId;
		this.postId = postId;
		this.userId = userId;
		this.content = content;
		this.timestamp=timestamp;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getTimestamp() {
	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");
	    return timestamp.format(formatter);
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public void setCommentId(long commentId) {
		this.commentId = commentId;
	}
	public long getCommentId() {
		return commentId;
	}
    
	public void setUserId(long userId) {
		this.userId = userId;
	}
	public void setPostId(long postId) {
		this.postId = postId;
	}
	public long getUserId() {
		return userId;
	}

	public long getPostId() {
		return postId;
	}
	

}
