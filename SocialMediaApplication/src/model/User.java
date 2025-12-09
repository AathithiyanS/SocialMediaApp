package model;

public class User {
	private long userId;
	private String username;
	private String password;
	private String name;
	private int age;
	private String email;
	private String bio;
	private boolean isPrivate;
	private boolean isAdmin;
	private boolean isDeleted;
//	private List<Long> posts = new ArrayList<>();
//	private List<Long> followers = new ArrayList<>();
//	private List<Long> following = new ArrayList<>();
//	private List<Long> followRequests = new ArrayList<>();
//	private Map<Long, List<Long>> chatList = new HashMap<>();
//	private List<Long> blockedUsers = new ArrayList<>();
	

	public User(String username, String password, String name, int age, String email, String bio, boolean isPrivate) {
		// this.userId = id++;
		this.username = username;
		this.password = password;
		this.name = name;
		this.age = age;
		this.email = email;
		this.bio = bio;
		this.isPrivate = isPrivate;
	}

	public User(long userId, String username, String password, String name, int age, String email, String bio,
			boolean isPrivate) {
		this.userId = userId;
		this.username = username;
		this.password = password;
		this.name = name;
		this.age = age;
		this.email = email;
		this.bio = bio;
		this.isPrivate = isPrivate;
	}

	public User(long userId, String username, String name) {
		// TODO Auto-generated constructor stub
		this.userId = userId;
		this.username = username;
		this.name = name;
	}

	public User(String username, String password) {
		this.username=username;
		this.password=password;
	}

	public void setUserId(long userId) {
		this.userId = userId;
	}

	public long getUserId() {
		return userId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getBio() {
		return bio;
	}

	public void setBio(String bio) {
		this.bio = bio;
	}

	public boolean getIsPrivate() {
		return isPrivate;
	}

	public void setPrivate(boolean isPrivate) {
		this.isPrivate = isPrivate;
	}
    /*
	public List<Long> getFollowers() {
		return followers;
	}

	public List<Long> getFollowing() {
		return following;
	}

	public List<Long> getFollowRequests() {
		return followRequests;
	}
	/*
	 * public void addToPosts(long postId) { posts.add(postId); } public List<Long>
	 * getPosts() { return posts; }
	 */
    /*
	public Map<Long, List<Long>> getChatList() {
		return chatList;
	}

	public void newChat(long receiverId) {
		chatList.put(receiverId, new ArrayList<>());
	}

	public void deleteChat(long receiverId) {
		chatList.remove(receiverId);
	}

	public void addMessage(long receiverId, long messageId) {
		List<Long> messages = chatList.get(receiverId);
		messages.add(messageId);
	}

	public void deleteMessage(long receiverId, long messageId) {
		List<Long> messages = chatList.get(receiverId);
		messages.remove(messageId);
	}

	public List<Long> getBlockedUsers() {
		return blockedUsers;
	}
*/
/*
	public boolean isfollowing(long userId) {
		if (following.contains(userId)) {
			return true;
		}
		return false;
	}

	public boolean isfollower(long userId) {
		if (followers.contains(userId)) {
			return true;
		}
		return false;
	}

	public void addToFollowing(long userId) {
		following.add(userId);
	}

	public void removeFromFollowing(long userId) {
		following.remove(userId);
	}

	public void addToFollowers(long userId) {
		followers.add(userId);
	}

	public void removeFromFollowers(long userId) {
		followers.remove(userId);
	}

	public void addFollowRequest(long userId) {
		if (!followRequests.contains(userId)) {
			followRequests.add(userId);
		}
	}

	public void removeFollowRequest(long userId) {
		followRequests.remove(userId);
	}

	public void acceptFollowRequest(long userId) {
		if (followRequests.contains(userId)) {
			addToFollowers(userId);
			followRequests.remove(userId);
		}
	}

	public void rejectFollowRequest(long userId) {
		followRequests.remove(userId);
	}
	public void blockUser(long userId) {
		if (!blockedUsers.contains(userId)) {
			blockedUsers.add(userId);

		//	removeFromFollowers(userId);
		//	removeFromFollowing(userId);
		//	removeFollowRequest(userId);
			System.out.println("User blocked successfully.");
		} else {
			System.out.println("User is already blocked.");
		}
	}

	public void unblockUser(long userId) {
		if (blockedUsers.contains(userId)) {
			blockedUsers.remove(userId);
			System.out.println("User unblocked successfully.");
		} else {
			System.out.println("This user is not in your blocked list.");
		}
	}

	public boolean isBlocked(long userId) {
		return blockedUsers.contains(userId);
	}
 */

	public boolean isAdmin() {
		return isAdmin;
	}

	public void setAdmin(boolean isAdmin) {
		this.isAdmin = isAdmin;
	}

	public boolean isDeleted() {
		return isDeleted;
	}

	public void setDeleted(boolean isDeleted) {
		this.isDeleted = isDeleted;
	}
}
