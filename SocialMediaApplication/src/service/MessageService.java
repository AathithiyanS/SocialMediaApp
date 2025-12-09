package service;

public class MessageService {
	/* public static Map<Long, Message> messages = new HashMap<>();

	public Map<Long, List<Long>> viewAllChats(User user) throws Exception {
		if (user == null) {
			throw new Exception("No user found.");
		}
		return user.getChatList();
	}

	public List<Long> viewChat(User user, long otherUserId) throws Exception {
		if (user == null) {
			throw new Exception("No user found.");
		}
		List<Long> chat = user.getChatList().get(otherUserId);
		if (chat == null) {
			throw new Exception("No chat exists with user ID: " + otherUserId);
		}
		return chat;
	}
	 */
}
