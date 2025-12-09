package model;

import java.time.*;
import java.time.format.DateTimeFormatter;

public class Post {
	static long id = 1;
	private long postId;
	private long userId;
	private String content;
	private LocalDateTime timestamp;
//	private List<Long> likedUsers=new ArrayList<>();
//	private List<Long> comments=new ArrayList<>();

	public Post(long userId, String content) {
		// this.postId = id++;
		this.userId = userId;
		this.content = content;
		this.timestamp = LocalDateTime.now();
	}
	public Post(long postId,long userId, String content,LocalDateTime timestamp) {
		this.postId = postId;
		this.userId = userId;
		this.content = content;
		this.timestamp = timestamp;
	}

	public Post() {
		
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public long getPostId() {
		return postId;
	}

	public long getUserId() {
		return userId;
	}

   /*
	public List<Long> getLikedUsers() {
		return likedUsers;
	}
	public List<Long> getComments() {
		return comments;
	}
	public void addLike(User user) {
		likedUsers.add(user.getUserId());
	}
	
	public void removeLike(User user) {
		likedUsers.remove(user.getUserId());
	}
    */
	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public String getTimestamp() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");
		return timestamp.format(formatter);
	}


	public void setPostId(long postId) {
		this.postId = postId;
	}

	public void setUserId(long userId) {
		this.userId = userId;
	}

	

}
