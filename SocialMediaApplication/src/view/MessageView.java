package view;

import java.util.*;

import dao.BlockDAO;
import dao.MessageDAO;
import dao.UserDAO;
import model.Message;
import model.SocialMediaApp;
import model.User;
import utils.InputHandling;

public class MessageView {
	private Scanner sc = new Scanner(System.in);
	private UserDAO userDAO = new UserDAO();
	private MessageDAO messageDAO = new MessageDAO();
	private BlockDAO blockDAO = new BlockDAO();

	public void viewAllChats(User user) {
		try {
			List<Long> allChats = messageDAO.getChatList(user.getUserId());
			if (allChats.isEmpty()) {
				System.out.println("You have no chats.");
				return;
			}
			System.out.println("All Chats: ");

			for (Long otherUser : allChats) {
				System.out.println("- " + userDAO.getUsername(otherUser));
			}
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
	}

	public void viewChat(User sender, User receiver) {
		try {
			List<Message> messages = messageDAO.getMessages(sender.getUserId(), receiver.getUserId());
			String receiverName = receiver.getUsername();
			if (messages == null || messages.isEmpty()) {
				System.out.println("No messages with " + receiverName + ".");
				return;
			}
			System.out.println("-----------------------------------------");
			System.out.println("Receiver : " + receiverName);
			System.out.println("-----------------------------------------");

			for (Message msg : messages) {
				String senderName = userDAO.getUsername(msg.getSenderId());
				System.out.println("Message ID : " + msg.getMessageId());
				System.out.println("From       : " + senderName);
				System.out.println("Time       : " + msg.getTimestamp());
				System.out.println("Message    : " + msg.getContent());
				System.out.println("-----------------------------------------");
			}
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
	}

	public void openChat(User user) {
		System.out.print("Enter the username of the user to view chat: ");
		String username = sc.nextLine();
		if (InputHandling.inputHelper(username)) {
			return;
		}
		if (!userDAO.userExists(username)) {
			System.out.println("No user found with that username!");
			return;
		}
		SocialMediaApp.socialMediaApp.messageMenu(user, userDAO.getUserByName(username));
	}

	public void newChat(User user) {
		while (true) {
			try {
				System.out.print("Enter username to start a new chat: ");
				String username = sc.nextLine();
				if (InputHandling.inputHelper(username)) {
					return;
				}
				if (username.isEmpty()) {
					throw new Exception("Username cannot be empty!");					
				}
				if (!userDAO.userExists(username)) {
					throw new Exception("No user found.");					
				}
				if (username.equals(userDAO.getUsername(user.getUserId()))) {
					throw new Exception("You cannot chat with yourself!");
				}

				User receiver = userDAO.getUserByName(username);
				long receiverId = receiver.getUserId();
				if (blockDAO.isBlocked(receiverId, user.getUserId())) {
					System.out.println("You cannot chat with " + receiver.getUsername());
					return;
				}
				if (messageDAO.getChatList(user.getUserId()).contains(receiverId)) {
					System.out.println("Chat with " + username + " already exists.");
					return;
				}

				System.out.println("New chat started with " + username + ".");
				SocialMediaApp.socialMediaApp.messageMenu(user, receiver);
				return;
			} catch (Exception e) {
				System.out.println(e.getMessage());
			}
		}
	}

	public void deleteChat(User user) {
		while (true) {
			try {
				System.out.print("Enter username of the chat to delete: ");
				String username = sc.nextLine();
				if (InputHandling.inputHelper(username)) {
					return;					
				}
				if (username.isEmpty()) {
					throw new Exception("Username cannot be empty!");					
				}
				if (!userDAO.userExists(username)) {
					throw new Exception("No user found.");					
				}
				
				long receiverId = userDAO.getUserByName(username).getUserId();
				if (!messageDAO.getChatList(user.getUserId()).contains(receiverId)) {
					System.out.println("There is no chat with " + username + ".");
					return;
				}

				messageDAO.deleteChat(user.getUserId(), receiverId);
				System.out.println("Chat with " + username + " has been deleted successfully.");
				return;
			} catch (Exception e) {
				System.out.println(e.getMessage());
			}
		}
	}

	public void newMessage(User sender, User receiver) {
		if (blockDAO.isBlocked(receiver.getUserId(), sender.getUserId())) {
			System.out.println("You cannot chat with " + receiver.getUsername());
			return;
		}
		long receiverId = receiver.getUserId();
		System.out.print("Enter your message: ");
		String content = sc.nextLine();
		if (InputHandling.inputHelper(content)) {
			return;			
		}
		if (content.isEmpty()) {
			System.out.println("Message cannot be empty!");
			return;
		}

		Message newMessage = new Message(sender.getUserId(), receiverId, content);
		messageDAO.newMessage(newMessage);
		System.out.println("Message sent successfully at " + newMessage.getTimestamp() + "\n");
	}

	public void editMessage(User user, User receiver) {
		while (true) {
			try {
				long receiverId = receiver.getUserId();
				List<Message> messages = messageDAO.getMessages(user.getUserId(), receiverId);

				if (messages == null || messages.isEmpty()) {
					System.out.println("No messages found with " + userDAO.getUsername(receiverId) + ".");
					return;
				}
				System.out.print("Enter the message ID you want to edit: ");
				String input = sc.nextLine();
				if (InputHandling.inputHelper(input)) {
					return;					
				}

				long msgId = Long.parseLong(input);				
				Message messageToEdit = null;
				for (Message message : messages) {
					if (message.getMessageId() == msgId) {
						messageToEdit = message;
						break;
					}
				}
				if (messageToEdit == null) {
					System.out.println("Invalid message ID!");
					return;
				}

				if (messageToEdit.getSenderId() != user.getUserId()) {
					System.out.println("You can only edit your own messages!");
					return;
				}
				System.out.print("Enter new content for the message: ");
				String newContent = sc.nextLine();
				if (InputHandling.inputHelper(newContent)) {
					return;					
				}
				if (newContent.isEmpty()) {
					System.out.println("Message content cannot be empty!");
					continue;
				}

				messageDAO.updateMessage(msgId, newContent);
				System.out.println("Message edited successfully!");
				return;
			} catch (NumberFormatException e) {
				System.out.println("Enter a valid number for message ID!");
			} catch (Exception e) {
				System.out.println("Error :" + e.getMessage());
			}
		}
	}

	public void deleteMessage(User user, User receiver) {
		while (true) {
			try {
				List<Message> messages = messageDAO.getMessages(user.getUserId(), receiver.getUserId());
				if (messages == null || messages.isEmpty()) {
					System.out.println("No messages found with " + receiver.getUsername() + ".");
					return;
				}
				System.out.print("Enter the message ID to delete: ");
				String input = sc.nextLine();
				if (InputHandling.inputHelper(input)) {
					return;					
				}

				long msgId = Long.parseLong(input);
				Message selected = null;
				for (Message m : messages) {
					if (m.getMessageId() == msgId) {
						selected = m;
						break;
					}
				}
				if (selected == null) {
					System.out.println("Invalid message ID!");
					return;
				}
				if (selected.getSenderId() != user.getUserId()) {
					System.out.println("You can only delete your own messages!");
					return;
				}

				messageDAO.deleteMessage(msgId);
				System.out.println("Message deleted successfully!");
				return;
			} catch (NumberFormatException e) {
				System.out.println("Please enter a valid number for message ID!");
			} catch (Exception e) {
				System.out.println("Error while deleting message: " + e.getMessage());
			}
		}
	}
}
