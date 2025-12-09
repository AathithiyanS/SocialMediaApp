package view;

import java.util.*;

import dao.CommentDAO;
import dao.FollowDAO;
import dao.PostDAO;
import dao.UserDAO;
import model.*;
import utils.InputHandling;

public class AdminView {
	private Scanner sc = new Scanner(System.in);
	private UserView userView = new UserView();
	private PostView postView = new PostView();
	private CommentView commentView = new CommentView();
	private UserDAO userDAO=new UserDAO();
	private PostDAO postDAO=new PostDAO();
	private CommentDAO commentDAO=new CommentDAO();
	private FollowDAO followDAO= new FollowDAO();
	
	public void viewAllUsers() {

		System.out.println("All Users :");
		List<User> users=userDAO.getAllUsers();
		for (User user : users) {
			System.out.println("UserID: " + user.getUserId() + " | Username: "
					+user.getUsername()  + " | Name: "+user.getName());
		}
		while (true) {
			try {
				System.out.print("\nEnter UserID to view profile or 'exit' to go back: ");
				String input = sc.nextLine();
				if (InputHandling.inputHelper(input)) {
					return;					
				}
				long userId = Long.parseLong(input);
				String username = userDAO.getUsername(userId);
				if (username == null) {
					System.out.println("User not found. Try again.");
					continue;
				}

				User selectedUser = userDAO.getUserByName(username);
				viewUserProfile(selectedUser);
				break;
			} catch (NumberFormatException e) {
				System.out.println("Enter a valid number.");
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void viewUserProfile(User user) {
		while (true) {
			try {
				System.out.println("User Profile :");
				System.out.println("Username: " + user.getUsername());
				System.out.println("Name: " + user.getName());
				System.out.println("Age: " + user.getAge());
				System.out.println("Email: " + user.getEmail());
				System.out.println("Bio: " + user.getBio());
				System.out.println("Followers: " + followDAO.getFollowers(user.getUserId()).size());
				System.out.println("Following: " + followDAO.getFollowing(user.getUserId()).size());
				System.out.println("\n1. View user's posts");
				System.out.println("2. Delete this user");
				System.out.println("3. Back");

				String input = sc.nextLine();
				if (InputHandling.inputHelper(input)) {
					return;					
				}
				int choice = Integer.parseInt(input);
				switch (choice) {
				case 1:
					viewUserPosts(user);
					break;
				case 2:
					userView.deleteUser(user);
					return;
				case 3:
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

	public void viewUserPosts(User user) {
		if (postDAO.getUserPosts(user.getUserId()).isEmpty()) {
			System.out.println("User has no posts.");
			return;
		}
		try {
			System.out.println("User's Posts :");
			for (Post post : postDAO.getUserPosts(user.getUserId())) {
				System.out.println("PostID: " + post.getPostId() + " | Content: "
						+ post.getContent().substring(0, Math.min(20, post.getContent().length())) + "...");
			}
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}

		while (true) {
			try {
				System.out.print("Enter Post ID to view or 'exit' to go back: ");
				String input = sc.nextLine();
				if (InputHandling.inputHelper(input)) {
					return;					
				}
				long postId = Long.parseLong(input);

				if (!postDAO.postExists(postId)) {
					System.out.println("Post not found. Try again.");
					continue;
				}

				Post post = postDAO.getPost(postId);
				viewPostDetails(user, post);
				break;
			} catch (NumberFormatException e) {
				System.out.println("Enter a valid number.");
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void viewPostDetails(User user, Post post) {
		while (true) {
			try {
				postView.viewPost(post);
				System.out.println("1. View comments");
				System.out.println("2. Delete post");
				System.out.println("3. Back");

				String input = sc.nextLine();
				if (InputHandling.inputHelper(input)) {
					return;					
				}
				int choice = Integer.parseInt(input);
				switch (choice) {
				case 1:
					viewPostComments(user, post);
					break;
				case 2:
					postView.deletePost(user, post);
					return;
				case 3:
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

	public void viewPostComments(User user, Post post) {
		if (commentDAO.getAllComments(post.getPostId()).isEmpty()) {
			System.out.println("No comments on this post.");
			return;
		}
		try {
			System.out.println("Comments :");
			for (Comment comment : commentDAO.getAllComments(post.getPostId())) {
				System.out.println("CommentID: " + comment.getCommentId() + " | User: "
						+ userDAO.getUsername(comment.getUserId()) + " | "
						+ comment.getContent().substring(0, Math.min(20, comment.getContent().length())) + "...");
			}
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}

		while (true) {
			try {
				System.out.print("\nEnter Comment ID to delete or 'exit' to go back: ");
				String input = sc.nextLine();
				if (InputHandling.inputHelper(input)) {
					return;					
				}

				long commentId = Long.parseLong(input);
				Comment comment = commentDAO.getComment(commentId);
				if (comment == null) {
					System.out.println("Comment not found. Try again.");
					continue;
				}

				commentView.deleteComment(userDAO.getUserByName(userDAO.getUsername(comment.getUserId())), post);
				break;
			} catch (NumberFormatException e) {
				System.out.println("Enter a valid number.");
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void viewAllPosts() {
		if (postDAO.getAllPosts().isEmpty()) {
			System.out.println("No posts found.");
			return;
		}
		try {
			System.out.println("All Posts :");
			for (Post post : postDAO.getAllPosts()) {
				String username = userDAO.getUsername(post.getUserId());
				System.out.println("PostID: " + post.getPostId() + " | User: " + username + " | Content: "
						+ post.getContent().substring(0, Math.min(20, post.getContent().length())) + "...");
			}
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}

		while (true) {
			try {
				System.out.print("\nEnter Post ID to view or 'exit' to go back: ");
				String input = sc.nextLine();
				if (InputHandling.inputHelper(input)) {
					return;
				}
				
				long postId = Long.parseLong(input);
				Post post = postDAO.getPost(postId);
				if (post == null) {
					System.out.println("Post not found. Try again.");
					continue;
				}
				User postOwner = userDAO.getUserById(post.getUserId());
				viewPostDetails(postOwner, post);
				break;
			} catch (NumberFormatException e) {
				System.out.println("Enter a valid number.");
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}
}
