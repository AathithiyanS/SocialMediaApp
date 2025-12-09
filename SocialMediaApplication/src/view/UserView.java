package view;

import java.time.format.DateTimeFormatter;
import java.util.*;
import dao.BlockDAO;
import dao.FollowDAO;
import dao.PostDAO;
import dao.UserDAO;
import model.*;
import utils.InputHandling;
import utils.Validator;

public class UserView {
	private Scanner sc = new Scanner(System.in);
	private PostView postView = new PostView();
	private UserDAO userDAO = new UserDAO();
	private PostDAO postDAO = new PostDAO();
	private FollowDAO followDAO = new FollowDAO();
	private BlockDAO blockDAO = new BlockDAO();
	private static User admin = new User("admin", "Admin@123");

	public void signUp() {
		String username = null;
		String password = null;
		String name = null;
		int age = 0;
		String email = null;
		boolean isPrivate = false;
		String bio = null;
		while (true) {
			try {
				System.out.print("Enter a username(at least 4 letters): ");
				username = sc.nextLine();
				if (InputHandling.inputHelper(username)) {
					return;
				}
				if (!Validator.isValidUsername(username)) {
					throw new Exception(
							"Username must have at least 4 characters and contain only Alphabets,numerics or .");
				}

				if (userDAO.userExists(username)) {
					throw new Exception("This username is already taken.");
				}
				break;
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
		while (true) {
			try {
				System.out.print("Enter your password: ");
				password = sc.nextLine();
				if (InputHandling.inputHelper(password)) {
					return;
				}
				if (!Validator.isValidPassword(password)) {
					throw new Exception(
							"Password must contain at least 8 characters,1 special case,1 uppercase and 1 number.");
				}
				break;
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
		while (true) {
			try {
				System.out.print("Enter your full name: ");
				name = sc.nextLine();
				if (InputHandling.inputHelper(name)) {
					return;
				}
				if (!Validator.isValidName(name)) {
					throw new Exception("Name can only contain letters and spaces.");
				}
				break;
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
		while (true) {
			try {
				System.out.print("Enter your age: ");
				String input = sc.nextLine();
				if (InputHandling.inputHelper(input)) {
					return;
				}
				age = Integer.parseInt(input);
				if (!Validator.isValidAge(age)) {
					throw new Exception("Age must be at least 13 years old.");
				}
				break;
			} catch (NumberFormatException e) {
				System.out.println("Enter a valid number for age.");
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
		while (true) {
			try {
				System.out.print("Enter your email: ");
				email = sc.nextLine();
				if (InputHandling.inputHelper(email)) {
					return;
				}
				if (!Validator.isValidEmail(email)) {
					throw new Exception("That is not a valid email.");
				}
				break;
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
		while (true) {
			try {
				System.out.print("Enter the bio (max 100 characters): ");
				bio = sc.nextLine();
				if (InputHandling.inputHelper(bio)) {
					return;
				}
				if (!Validator.isValidBio(bio)) {
					throw new Exception("Bio cannot be too long.");
				}
				break;
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
		while (true) {
			try {
				System.out.print("Do you want to make account Private? \n");
				System.out.print("1.Yes\n");
				System.out.print("2.No");
				String input = sc.nextLine();
				if (InputHandling.inputHelper(input)) {
					return;
				}
				int choice = Integer.parseInt(input);
				if (choice != 1 && choice != 2) {
					throw new Exception("Enter a valid option.");
				}
				if (choice == 1) {
					isPrivate = true;
				}
				break;
			} catch (NumberFormatException e) {
				System.out.println("Enter a valid number.");
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}

		User newUser = new User(username, password, name, age, email, bio, isPrivate);
		boolean created=userDAO.createUser(newUser);
		if(created) {
			System.out.println("Account " + newUser.getUsername() + " is created!");
		}else {
			System.out.println("Failed to create user.");			
		}
	}

	public void login() {
		String username = null;
		String password = null;
		while (true) {
			try {
				System.out.print("Enter your username: ");
				username = sc.nextLine();
				if (InputHandling.inputHelper(username)) {
					return;
				}
				if (username.isEmpty()) {
					throw new Exception("Username cannot be empty.");
				}

				if (!userDAO.userExists(username) && !username.equals("admin")) {
					throw new Exception("User not found.");
				}
				break;
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
		while (true) {
			try {
				System.out.print("Enter your password: ");
				password = sc.nextLine();
				if (InputHandling.inputHelper(password)) {
					return;
				}
				if (username.equals(admin.getUsername())
						&& (password.equals(admin.getPassword()))) {
					System.out.println("Login successful for admin!");
					SocialMediaApp.socialMediaApp.adminMenu();
					break;
				}
				if (password.isEmpty()) {
					throw new Exception("Password cannot be empty.");
				}
				User user = userDAO.getUserByName(username);
				if (user == null) {
					System.out.println("User is null");
				}
				if (user.getPassword().equals(password)) {
					System.out.println("Login successful for the account " + user.getName() + "!\n");
					SocialMediaApp.socialMediaApp.userMenu(user);
					break;
				} else {
					throw new Exception("Invalid password.");
				}
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void editUsername(User user) {
		while (true) {
			try {
				System.out.print("Enter new username (at least 4 letters): ");
				String newUsername = sc.nextLine();
				if (newUsername.equalsIgnoreCase("exit")) {
					return;
				}
				if (!Validator.isValidUsername(newUsername)) {
					throw new Exception(
							"Username must have at least 4 characters and contain only Alphabets,numerics or .");
				}
				if (newUsername.equalsIgnoreCase(user.getUsername())) {
					throw new Exception("New username cannot be the same as your current one.");
				}
				if (userDAO.userExists(newUsername)) {
					throw new Exception("This username is already taken.");
				}
				
				boolean updated=userDAO.updateUsername(user.getUserId(), newUsername);
				if (updated) {
					System.out.println("Username updated successfully!");
					user.setUsername(newUsername);
				} else {
					System.out.println("Failed to update.");
				}
				break;
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void editPassword(User user) {
		while (true) {
			try {
				System.out.print("Enter new password: ");
				String newPassword = sc.nextLine();
				if (newPassword.equalsIgnoreCase("exit")) {
					return;
				}
				if (!Validator.isValidPassword(newPassword)) {
					throw new Exception(
							"Password must contain at least 8 characters, 1 uppercase, 1 number, 1 special character.");
				}
				if (newPassword.equals(user.getPassword())) {
					throw new Exception("New password cannot be the same as your current one.");
				}
				
				boolean updated=userDAO.updatePassword(user.getUserId(), newPassword);
				if (updated) {
					System.out.println("Password updated successfully!");
					user.setPassword(newPassword);
				} else {
					System.out.println("Failed to update.");
				}
				break;
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void editName(User user) {
		while (true) {
			try {
				System.out.print("Enter new full name: ");
				String newName = sc.nextLine();
				if (newName.equalsIgnoreCase("exit")) {
					return;
				}
				if (!Validator.isValidName(newName)) {
					throw new Exception("Name can only contain letters and spaces.");
				}
				if (newName.equals(user.getName())) {
					throw new Exception("New name cannot be the same as your current one.");
				}
				
				boolean updated=userDAO.updateName(user.getUserId(), newName);
				if(updated) {
					System.out.println("Name updated successfully!");
					user.setName(newName);
				} else {
					System.out.println("Failed to update.");
				}
				break;
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void editAge(User user) {
		while (true) {
			try {
				System.out.print("Enter new age: ");
				String input = sc.nextLine();
				if (input.equalsIgnoreCase("exit")) {
					return;
				}
				int newAge = Integer.parseInt(input);
				if (!Validator.isValidAge(newAge)) {
					throw new Exception("Age must be at least 13 years old.");
				}
				if (newAge == user.getAge()) {
					throw new Exception("New age cannot be the same as your current one.");
				}
				
				boolean updated=userDAO.updateAge(user.getUserId(), newAge);
				if(updated) {
					System.out.println("Age updated successfully!");
					user.setAge(newAge);
				} else {
					System.out.println("Failed to update.");
				}
		
				break;
			} catch (NumberFormatException e) {
				System.out.println("Enter a valid number for age.");
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void editEmail(User user) {
		while (true) {
			try {
				System.out.print("Enter new email: ");
				String newEmail = sc.nextLine();
				if (newEmail.equalsIgnoreCase("exit")) {
					return;
				}
				if (!Validator.isValidEmail(newEmail)) {
					throw new Exception("That is not a valid email.");
				}
				if (newEmail.equalsIgnoreCase(user.getEmail())) {
					throw new Exception("New email cannot be the same as your current one.");
				}
				
				boolean updated=userDAO.updateEmail(user.getUserId(), newEmail);
				if(updated) {
					System.out.println("Email updated successfully!");
					user.setEmail(newEmail);
				} else {
					System.out.println("Failed to update.");
				}
				break;
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void editBio(User user) {
		while (true) {
			try {
				System.out.print("Enter new bio (max 100 characters): ");
				String newBio = sc.nextLine();
				if (newBio.equalsIgnoreCase("exit")) {
					return;
				}
				if (!Validator.isValidBio(newBio)) {
					throw new Exception("Bio cannot be too long.");
				}
				if (newBio.equals(user.getBio())) {
					throw new Exception("New bio cannot be the same as your current one.");
				}
				
				boolean updated=userDAO.updateBio(user.getUserId(), newBio);
				if(updated) {
					System.out.println("Bio updated successfully!");
					user.setBio(newBio);
				} else {
					System.out.println("Failed to update.");
				}
				break;
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void viewProfile(User user) throws Exception {

		System.out.println("--- YOUR PROFILE ---");
		System.out.println("Name: " + user.getName());
		System.out.println("Bio: " + user.getBio());
		System.out.println("Private Account: " + (user.getIsPrivate() ? "Yes" : "No"));
		System.out.println("Followers Count: " + followDAO.getFollowers(user.getUserId()).size());
		System.out.println("Following Count: " + followDAO.getFollowing(user.getUserId()).size());
		List<Post> posts = postDAO.getUserPosts(user.getUserId());
		if (posts.isEmpty()) {
			System.out.println("No posts.\n");
		} else {
			System.out.println("Your Posts:");
			for (Post post : posts) {
				postView.viewPost(post);
			}
		}
	}

	public void viewUser(User currentUser, User profileUser) throws Exception {
		boolean isBlocked=blockDAO.isBlocked(profileUser.getUserId(), currentUser.getUserId());

		System.out.println("--- USER PROFILE ---");
		System.out.println("Name: " + profileUser.getName());
		System.out.println("Bio: " + profileUser.getBio());
		if(isBlocked) {
			System.out.println("You can't interact with this account.\n");		
			return;
		}
		System.out.println("Private Account: " + (profileUser.getIsPrivate() ? "Yes" : "No"));
		System.out.println("Followers Count: " + followDAO.getFollowers(profileUser.getUserId()).size());
		System.out.println("Following Count: " + followDAO.getFollowing(profileUser.getUserId()).size());
		boolean isFollowing = followDAO.isFollowing(currentUser.getUserId(), profileUser.getUserId());
		if (profileUser.getIsPrivate() && !isFollowing) {
			System.out.println("\nThis account is private. Follow to see posts.\n");
			return;
		}

		List<Post> posts = postDAO.getUserPosts(profileUser.getUserId());
		if (posts.isEmpty()) {
			System.out.println("No posts.\n");
		} else {
			System.out.println("POSTS:");
			for (Post post : posts) {
				postView.viewPost(post);
			}
		}
	}

	public void searchUser(User user) {

		String username = null;
		while (true) {
			try {
				System.out.print("Enter the username: ");
				username = sc.nextLine();
				if (InputHandling.inputHelper(username))
					return;
				if (username.isEmpty())
					throw new Exception("Username cannot be empty.");
				if (!userDAO.userExists(username))
					throw new Exception("User not found.");
				break;
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
		try {
			User foundUser = userDAO.getUserByName(username);
			viewUser(user, foundUser);

			boolean following = followDAO.isFollowing(user.getUserId(), foundUser.getUserId());
			boolean requestPending = followDAO.isFollowRequestPending(user.getUserId(), foundUser.getUserId());
			boolean isBlocked = blockDAO.isBlocked(user.getUserId(), foundUser.getUserId());
			boolean blockedByTarget = blockDAO.isBlocked(foundUser.getUserId(), user.getUserId());
			if (blockedByTarget) {
				System.out.println(foundUser.getUsername() + " have blocked you.");
			} else if (following) {
				System.out.println("You are following " + foundUser.getUsername() + ".");
			} else if (requestPending) {
				System.out.println("Follow request already sent to " + foundUser.getUsername() + ".");
			}
			while (true) {
				if (following) {
					System.out.println("1. Unfollow");
				} else if (requestPending) {
					System.out.println("1. Cancel Follow Request");
				} else if (!blockedByTarget) {
					System.out.println("1. Follow");
				}

				if (isBlocked) {
					System.out.println("2. Unblock " + foundUser.getUsername());
				} else {
					System.out.println("2. Block " + foundUser.getUsername());
				}
				System.out.println("3. Back");
				System.out.print("\nEnter your choice: ");
				try {
					String input = sc.nextLine();
					if (InputHandling.inputHelper(input)) {
						return;
					}
					int choice = Integer.parseInt(input);
					switch (choice) {
					case 1:
						if (blockedByTarget) {
							return;
						} else if (following) {
							followDAO.removeFollow(user.getUserId(), foundUser.getUserId());
							following = false;
							System.out.println("Unfollowed successfully!");
						} else if (requestPending) {
							followDAO.removeFollow(user.getUserId(), foundUser.getUserId());
							requestPending = false;
							System.out.println("Follow request canceled successfully.");
						} else {
							if (foundUser.getIsPrivate()) {
								followDAO.createFollow(new Follow(user.getUserId(), foundUser.getUserId(), false));
								requestPending = true;
								System.out.println("Follow request sent to " + foundUser.getUsername() + ".");
							} else {
								followDAO.createFollow(new Follow(user.getUserId(), foundUser.getUserId(), true));
								following = true;
								System.out.println("You started following " + foundUser.getUsername() + "!");
							}
						}
						break;
					case 2:
						if (isBlocked) {
							boolean unblocked=blockDAO.removeBlock(user.getUserId(), foundUser.getUserId());
							if(unblocked) {
								isBlocked = false;
								System.out.println("You unblocked " + foundUser.getUsername() + ".");								
							}else {
								System.out.println("Failed to unblock.");																
							}
							
						} else {
							boolean blocked=blockDAO.addBlock(new Block(user.getUserId(), foundUser.getUserId()));
							if(blocked) {
								isBlocked = true;
								System.out.println("You blocked " + foundUser.getUsername() + ".");
							}else {
								System.out.println("Failed to block.");								
							}

							if (following) {
								followDAO.removeFollow(user.getUserId(), foundUser.getUserId());
								following = false;
							}
							if (followDAO.isFollowing(foundUser.getUserId(), user.getUserId())) {
								followDAO.removeFollow(foundUser.getUserId(), user.getUserId());
							}
							if (requestPending) {
								followDAO.removeFollow(user.getUserId(), foundUser.getUserId());
								requestPending = false;
							}
						}
						break;
					case 3:
						return;
					default:
						System.out.println("Invalid option. Please try again.");
					}
				} catch (NumberFormatException e) {
					System.out.println("Enter a valid number.");
				} catch (Exception e) {
					System.out.println("Error: " + e.getMessage());
				}
			}
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
	}

	public void getFollowing(User user) {
		try {
			List<Follow> following = followDAO.getFollowing(user.getUserId());
			if (following.isEmpty()) {
				System.out.println("This account does not follow any users.");
				return;
			}
			System.out.println("Following of " + user.getName() + ":");

			for (Follow f : following) {
				String username = userDAO.getUsername(f.getFollowingId());
				User followedUser = userDAO.getUserByName(username);

				System.out.println("Username: " + followedUser.getUsername() + "  Name: " + followedUser.getName());
			}
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
	}

	public void getFollowers(User user) {
		try {
			List<Follow> followers = followDAO.getFollowers(user.getUserId());
			if (followers.isEmpty()) {
				System.out.println("This account does not have any followers.");
				return;
			}
			System.out.println("Followers of " + user.getName() + ":");

			for (Follow f : followers) {
				String username = userDAO.getUsername(f.getFollowerId());
				User follower = userDAO.getUserByName(username);

				System.out.println("Username: " + follower.getUsername() + "  Name: " + follower.getName());
			}

		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
	}

	public void viewFollowRequests(User user) {

		List<Follow> requests = followDAO.getPendingRequests(user.getUserId());
		if (requests.isEmpty()) {
			System.out.println("No follow requests.");
			return;
		}
		System.out.println("Pending follow requests:");
		for (Follow follow : requests) {
			String username = userDAO.getUsername(follow.getFollowerId());
			System.out.println("- " + username);
		}

		while (true) {
			try {
				System.out.println("\nEnter username to accept/reject (type 'exit' to go back):");
				String input = sc.nextLine();
				if (input.equalsIgnoreCase("exit")) {
					return;
				}
				User requester = userDAO.getUserByName(input);
				if (requester == null) {
					System.out.println("Invalid username.");
					continue;
				}
				boolean isPending = followDAO.isFollowRequestPending(requester.getUserId(), user.getUserId());
				if (!isPending) {
					System.out.println("No pending request from this user.");
					continue;
				}
				System.out.println("1. Accept");
				System.out.println("2. Reject");
				String choiceInput = sc.nextLine();
				int choice;
				try {
					choice = Integer.parseInt(choiceInput);
				} catch (NumberFormatException e) {
					System.out.println("Please enter a valid number.");
					continue;
				}
				switch (choice) {
				case 1:
					followDAO.acceptFollowRequest(requester.getUserId(), user.getUserId());
					System.out.println("Follow request accepted.");
					break;
				case 2:
					followDAO.removeFollow(requester.getUserId(), user.getUserId());
					System.out.println("Follow request rejected.");
					break;
				default:
					System.out.println("Invalid choice.");
				}
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void viewPosts(User user) {
		try {
			List<Post> posts = postDAO.getUserPosts(user.getUserId());
			if (posts == null || posts.isEmpty()) {
				System.out.println("No posts to display.\n");
				return;
			}
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
			System.out.println("------------------------------------------------------------");
			System.out.println("--- YOUR POSTS ---");
			System.out.println("------------------------------------------------------------");
			for (Post post : posts) {
				System.out.println("Post ID : " + post.getPostId());
				System.out.println("Posted on: " + post.getTimestamp().formatted(formatter));
				System.out.println("Content  : " + post.getContent());
				System.out.println("------------------------------------------------------------");
			}

			System.out.print("Enter the Post ID to interact: ");
			String input = sc.nextLine();
			if (InputHandling.inputHelper(input)) {
				return;
			}

			long postId = Long.parseLong(input);
			Post selectedPost = postDAO.getPost(postId);
			if (selectedPost == null || selectedPost.getUserId() != user.getUserId()) {
				System.out.println("Invalid Post ID.");
				return;
			}
			
			SocialMediaApp.socialMediaApp.postMenu(user, selectedPost, false);

		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
	}

	public void viewFeed(User currentUser) {

		while (true) {
			try {
				System.out.println("\n--- FEED ---");
				System.out.println("1. View All Public Posts");
				System.out.println("2. View Posts From Users You Follow");
				System.out.println("3. Back");
				System.out.print("Enter your choice: \n");

				String input = sc.nextLine();
				if (InputHandling.inputHelper(input)) {
					return;
				}
				int choice = Integer.parseInt(input);
				switch (choice) {
				case 1:
					viewAllPublicPosts(currentUser);
					break;
				case 2:
					viewFollowingPosts(currentUser);
					break;
				case 3:
					return;
				default:
					System.out.println("Invalid option. Try again.");
				}
			} catch (NumberFormatException e) {
				System.out.println("Invalid input. Enter a number.");
			}
		}
	}

	public void viewAllPublicPosts(User user) {

		while (true) {
			try {
				List<Post> publicPosts = postDAO.getAllPublicPosts();
				if (publicPosts.isEmpty()) {
					System.out.println("No public posts to display.\n");
					return;
				}

				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
				System.out.println("------------------------------------------------------------");
				System.out.println("--- PUBLIC POSTS ---");
				System.out.println("------------------------------------------------------------");
				for (Post post : publicPosts) {
					User owner = userDAO.getUserById(post.getUserId());
					System.out.println("Post ID : " + post.getPostId());
					System.out.println("By      : " + (owner != null ? owner.getUsername() : "Unknown"));
					System.out.println("Time    : " + post.getTimestamp().formatted(formatter));
					System.out.println("Content : " + post.getContent());
					System.out.println("------------------------------------------------------------");
				}
				while (true) {
					System.out.print("Enter Post ID to interact: ");
					String input = sc.nextLine();
					if (InputHandling.inputHelper(input)) {
						return;
					}
					long postId;
					try {
						postId = Long.parseLong(input);
					} catch (NumberFormatException e) {
						System.out.println("Invalid number.Try again.\n");
						continue;
					}
					boolean exists = publicPosts.stream().anyMatch(p -> p.getPostId() == postId);
					if (!exists) {
						System.out.println("Post not available.\n");
						continue;
					}
					Post selectedPost = postDAO.getPost(postId);
					SocialMediaApp.socialMediaApp.postMenu(user, selectedPost, true);
					break;
				}
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void viewFollowingPosts(User currentUser) {
		while (true) {
			try {
				List<Post> followingPosts = postDAO.getFollowingUsersPosts(currentUser.getUserId());
				if (followingPosts.isEmpty()) {
					System.out.println("No posts from users you follow.\n");
					return;
				}
				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
				System.out.println("------------------------------------------------------------");
				System.out.println("--- POSTS FROM USERS YOU FOLLOW ---");
				System.out.println("------------------------------------------------------------");
				for (Post post : followingPosts) {
					User owner = userDAO.getUserById(post.getUserId());
					System.out.println("Post ID : " + post.getPostId());
					System.out.println("By      : " + (owner != null ? owner.getUsername() : "Unknown"));
					System.out.println("Time    : " + post.getTimestamp().formatted(formatter));
					System.out.println("Content : " + post.getContent());
					System.out.println("------------------------------------------------------------");
				}
				while (true) {
					System.out.print("Enter Post ID to interact: ");
					String input = sc.nextLine();
					if (InputHandling.inputHelper(input))
						return;
					long postId;
					try {
						postId = Long.parseLong(input);
					} catch (NumberFormatException e) {
						System.out.println("Invalid number.Try again.");
						continue;
					}
					boolean exists = followingPosts.stream().anyMatch(p -> p.getPostId() == postId);
					if (!exists) {
						System.out.println("Post not available.");
						continue;
					}
					Post selectedPost = postDAO.getPost(postId);
					SocialMediaApp.socialMediaApp.postMenu(currentUser, selectedPost, true);
					break;
				}
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void viewBlockedUsers(User user) {
		while (true) {
			try {
				List<Block> blockedList = blockDAO.getBlockedUsers(user.getUserId());
				if (blockedList.isEmpty()) {
					System.out.println("You haven’t blocked any users.\n");
					return;
				}
				System.out.println("\nBlocked Users:");
				for (Block block : blockedList) {
					String blockedUsername = userDAO.getUsername(block.getBlockedId());
					System.out.println("- " + blockedUsername);
				}
				int choice = 0;
				while (true) {
					try {
						System.out.println("1. Unblock a user");
						System.out.println("2. Back");
						System.out.print("Enter your choice: ");
						String input = sc.nextLine();
						if (InputHandling.inputHelper(input)) {
							return;
						}
						choice = Integer.parseInt(input);
						switch (choice) {
						case 1:
							System.out.print("Enter username to unblock: ");
							String username = sc.nextLine();
							if (InputHandling.inputHelper(username)) {
								return;
							}
							User unblockUser = userDAO.getUserByName(username);
							if (unblockUser == null) {
								System.out.println("User not found.");
								break;
							}
							if (!blockDAO.isBlocked(user.getUserId(), unblockUser.getUserId())) {
								System.out.println("This user is not in your blocked list.");
								break;
							}

							blockDAO.removeBlock(user.getUserId(), unblockUser.getUserId());

							System.out.println(username + " has been unblocked successfully.");
							break;
						case 2:
							return;
						default:
							System.out.println("Invalid option.");
						}
					} catch (NumberFormatException e) {
						System.out.println("Please enter a valid number.");
						continue;
					}
					break;
				}
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void deleteUser(User user) {

		while (true) {
			try {
				System.out.println("Do you want to delete this user?");
				System.out.print("1.Yes\n");
				System.out.print("2.No");
				int choice = Integer.parseInt(sc.nextLine());
				if (choice != 1 && choice != 2) {
					throw new Exception("Enter a valid option.");
				}
				if (choice == 1) {
					userDAO.deleteUser(user.getUserId());
					System.out.println("User deleted successfully!");
				} else if (choice == 2) {
					System.out.println("Deletion cancelled.");
				}
				break;
			} catch (NumberFormatException e) {
				System.out.println("Enter a valid number.");
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}
}
