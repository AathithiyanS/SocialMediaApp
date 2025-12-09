package service;


public class UserService {
	//static Scanner sc = new Scanner(System.in);
	// public static Map<Long, String> idToUsername = new HashMap<>();
	// public static Map<String, User> users = new HashMap<>();  

	/* 
	 public boolean userExists(String username) {
		return users.containsKey(username);
	}
	*/
	
    /*
	public User getUser(String username) throws Exception {
		if (!users.containsKey(username)) {
			throw new Exception("User with username '" + username + "' not found.");
		}
		return users.get(username);
	}
	public String getUsername(long userId) throws Exception {
		if (!idToUsername.containsKey(userId)) {
			throw new Exception("User with ID '" + userId + "' not found.");
		}
		return idToUsername.get(userId);
	}

 /*	public boolean isValidPassword(User user, String password) throws Exception {
		if (user == null) {
			throw new Exception("User object cannot be null.");
		}
		return user.getPassword().equals(password);
	}

	public void editUsername(User user, String newUsername) throws Exception {
		if (user == null) {
			throw new Exception("User object cannot be null.");
		}
		if (users.containsKey(newUsername)) {
			throw new Exception("The username '" + newUsername + "' is already taken.");
		}

		users.remove(user.getUsername());
		user.setUsername(newUsername);
		users.put(newUsername, user);
		idToUsername.put(user.getUserId(), newUsername);
	}

	public void deleteUser(String username) throws Exception {
		if (!users.containsKey(username)) {
			throw new Exception("User with username '" + username + "' does not exist.");
		}
		User user = users.get(username);

		for (Long followerId : user.getFollowers()) {
			String followerUsername = idToUsername.get(followerId);
			User follower = users.get(followerUsername);
			follower.removeFromFollowing(user.getUserId());
		}

		for (Long followingId : user.getFollowing()) {
			String followingUsername = idToUsername.get(followingId);
			User followingUser = users.get(followingUsername);
			followingUser.removeFromFollowers(user.getUserId());
		}
		users.remove(username);
		idToUsername.remove(user.getUserId());
	}
	*/
}
