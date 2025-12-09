package model;

import java.util.*;

import utils.InputHandling;
import view.AdminView;
import view.CommentView;
import view.MessageView;
import view.PostView;
import view.UserView;

public class SocialMediaApp {

	static Scanner sc = new Scanner(System.in);
	private UserView userView = new UserView();
	private PostView postView = new PostView();
	private CommentView commentView = new CommentView();
	private MessageView messageView = new MessageView();
	private AdminView adminView = new AdminView();
	public static SocialMediaApp socialMediaApp=new SocialMediaApp();
	
	public static void main(String[] args) {
		socialMediaApp.startMenu();
	}

	public void startMenu() {
		while (true) {
			System.out.println("1.SignUp");
			System.out.println("2.Login");
			System.out.println("Enter your choice:");
			try {
				int choice = Integer.parseInt(sc.nextLine());
				switch (choice) {
				case 1:
					userView.signUp();
					break;
				case 2:
					userView.login();
					break;
				default:
					System.out.println("Invalid option");
				}
			} catch (NumberFormatException e) {
				System.out.println("Enter a valid number.");
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void userMenu(User user) {
		while (true) {
			System.out.println("1.View Account");
			System.out.println("2.Edit Account");
			System.out.println("3.Search Users");
			System.out.println("4.View followers");
			System.out.println("5.View following");
			System.out.println("6.View follow requests");
			System.out.println("7.View Posts");
			System.out.println("8.Create Post");
			System.out.println("9.View Feed");
			System.out.println("10.View Chats");
			System.out.println("11.View blocked users");
			System.out.println("12.Delete Account");
			System.out.println("13.Logout");
			System.out.println("Enter your choice:");
			try {
				int choice = Integer.parseInt(sc.nextLine());
				switch (choice) {
				case 1:
					userView.viewProfile(user);
					break;
				case 2:
					editUserMenu(user);
					break;
				case 3:
					userView.searchUser(user);
					break;
				case 4:
					userView.getFollowers(user);
					break;
				case 5:
					userView.getFollowing(user);
					break;
				case 6:
					userView.viewFollowRequests(user);
					break;
				case 7:
					userView.viewPosts(user);
					break;
				case 8:
					postView.createPost(user);
					break;
				case 9:
					userView.viewFeed(user);
					break;
				case 10:
					chatMenu(user);
					break;
				case 11:
					userView.viewBlockedUsers(user);
					break;
				case 12:
					userView.deleteUser(user);
					return;
				case 13:
					System.out.println("User logged out.\n");
					return;
				default:
					System.out.println("Invalid option");
				}
			} catch (NumberFormatException e) {
				System.out.println("Enter a valid number.");
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void editUserMenu(User user) {
		while (true) {
			System.out.println("1. Edit username");
			System.out.println("2. Edit password");
			System.out.println("3. Edit name");
			System.out.println("4. Edit age");
			System.out.println("5. Edit email");
			System.out.println("6. Edit bio");
			System.out.println("7. Exit");
			System.out.println("Enter your choice:");
			try {
				int choice = Integer.parseInt(sc.nextLine());
				switch (choice) {
				case 1:
					userView.editUsername(user);
					break;
				case 2:
					userView.editPassword(user);
					break;
				case 3:
					userView.editName(user);
					break;
				case 4:
					userView.editAge(user);
					break;
				case 5:
					userView.editEmail(user);
					break;
				case 6:
					userView.editBio(user);
					break;
				case 7:
					System.out.println("Exiting...");
					return;
				default:
					System.out.println("Invalid option");
				}
			} catch (NumberFormatException e) {
				System.out.println("Enter a valid number.");
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void adminMenu() {
		while (true) {
			try {
				System.out.println("\nAdmin Menu:");
				System.out.println("1. View all users");
				System.out.println("2. View all posts");
				System.out.println("3. Exit Admin Panel");
				System.out.print("Enter your choice: ");
				String input = sc.nextLine();
				if (InputHandling.inputHelper(input))
					return;

				int choice = Integer.parseInt(input);

				switch (choice) {
				case 1:
					adminView.viewAllUsers();
					break;
				case 2:
					adminView.viewAllPosts();
					break;
				case 3:
					System.out.println("Exiting Admin Panel...");
					return;
				default:
					System.out.println("Invalid option. Try again.");
				}
			} catch (NumberFormatException e) {
				System.out.println("Enter a valid number.");
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void postMenu(User user, Post post, boolean isPublic) {
		while (true) {
			System.out.println("--- SELECTED POST ---");
			postView.viewPost(post);
			System.out.println("1.View Likes");
			System.out.println("2.View Comments");
			System.out.println("3.Share");
			if (!isPublic) {
				System.out.println("4.Edit");
				System.out.println("5.Delete");
			}
			System.out.println("6.Back");
			System.out.println("Enter your choice:");
			try {
				int choice = Integer.parseInt(sc.nextLine());
				switch (choice) {
				case 1:
					postView.viewLikes(post);
					postView.likePost(user, post);
					break;
				case 2:
					commentView.viewAllComments(user, post);
					break;
				case 3:
					postView.sharePost(user, post);
					break;
				case 4:
					postView.editPost(user, post);
					break;
				case 5:
					postView.deletePost(user, post);
					return;
				case 6:

					return;
				default:
					System.out.println("Invalid option");
				}
			} catch (NumberFormatException e) {
				System.out.println("Enter a valid number.");
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void commentMenu(User user, Post post) {
		if (user == null) {
			System.out.println("User is null is cmtMenu");
		}
		while (true) {
			try {
				System.out.println("1. Add a new comment");
				System.out.println("2. Edit a comment");
				System.out.println("3. Delete a comment");
				System.out.println("4. Go back");
				System.out.print("Enter your choice: ");

				int choice = Integer.parseInt(sc.nextLine());

				switch (choice) {
				case 1:
					commentView.createComment(user, post);
					break;
				case 2:
					commentView.editComment(user, post);
					break;
				case 3:
					commentView.deleteComment(user, post);
					return;
				case 4:
					return;
				default:
					throw new Exception("Enter a valid option.");
				}

			} catch (NumberFormatException e) {
				System.out.println("Enter a valid number.\n");
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage() + "\n");
			}
		}
	}

	public void chatMenu(User user) {
		while (true) {
			messageView.viewAllChats(user);
			System.out.println("\nChat Menu:");
			System.out.println("1. Open a chat");
			System.out.println("2. Create new chat");
			System.out.println("3. Delete chat");
			System.out.println("4. Back");
			System.out.print("Enter your choice: ");

			try {
				int choice = Integer.parseInt(sc.nextLine());
				switch (choice) {
				case 1:
					messageView.openChat(user);
					break;
				case 2:
					messageView.newChat(user);
					break;
				case 3:
					messageView.deleteChat(user);
					return;
				case 4:
					return;
				default:
					System.out.println("Invalid choice.");
				}
			} catch (NumberFormatException e) {
				System.out.println("Enter a valid number.");
			}catch (Exception e) {
				System.out.println("Error: " + e.getMessage() + "\n");
			}
		}
	}

	public void messageMenu(User user, User receiver) {
		while (true) {

			try {
				messageView.viewChat(user, receiver);
				System.out.println("\nMessage Menu:");
				System.out.println("1. New message");
				System.out.println("2. Edit a message");
				System.out.println("3. Delete a message");
				System.out.println("4. Back to ChatList");
				System.out.print("Enter your choice: ");
				int choice = Integer.parseInt(sc.nextLine());
				switch (choice) {
				case 1:
					messageView.newMessage(user, receiver);
					break;
				case 2:
					messageView.editMessage(user, receiver);
					break;
				case 3:
					messageView.deleteMessage(user, receiver);
					break;
				case 4:
					return;
				default:
					System.out.println("Invalid choice.");

				}
			} catch (NumberFormatException e) {
				System.out.println("Enter a valid number.");
			}catch (Exception e) {
				System.out.println("Error: " + e.getMessage() + "\n");
			}
		}
	}
}
