package view;

import java.util.List;
import java.util.Scanner;

import dao.CommentDAO;
import dao.LikeDAO;
import dao.MessageDAO;
import dao.PostDAO;
import dao.UserDAO;
import model.Like;
import model.Message;
import model.Post;
import model.User;
import utils.InputHandling;
import utils.Validator;

public class PostView {
	private Scanner sc = new Scanner(System.in);
	private UserDAO userDAO = new UserDAO();
	private PostDAO postDAO = new PostDAO();
	private CommentDAO commentDAO = new CommentDAO();
	private LikeDAO likeDAO = new LikeDAO();
	private MessageDAO messageDAO = new MessageDAO();

	public void createPost(User user) {

		String content = null;
		while (true) {
			try {
				System.out.println("Enter the post content: ");
				content = sc.nextLine();
				if (InputHandling.inputHelper(content)) {
					return;
				}
				if (!Validator.isValidContent(content)) {
					throw new Exception("Content cannot be empty.");
				}

				Post newPost = new Post(user.getUserId(), content);
				boolean created = postDAO.createPost(newPost);
				if (created) {
					System.out.println("Posted successfully!\n");
					viewPost(newPost);
				} else {
					System.out.println("Failed to post.\n");
				}
				break;
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void editPost(User user, Post post) {
		String newContent = null;
		while (true) {
			try {
				System.out.println("Enter the new content: ");
				newContent = sc.nextLine();
				if (InputHandling.inputHelper(newContent)) {
					return;
				}
				if (!Validator.isValidContent(newContent)) {
					throw new Exception("Content cannot be empty.");
				}

				boolean updated = postDAO.updatePost(post.getPostId(), newContent);
				if (updated) {
					System.out.println("Post edited successfully!");
					post.setContent(newContent);
					viewPost(postDAO.getPost(post.getPostId()));
				} else {
					System.out.println("Failed to update.\n");
				}
				return;
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void viewPost(Post post) {
		try {
			if (post == null) {
				System.out.println("No post to display.\n");
				return;
			}
			String username = userDAO.getUsername(post.getUserId());

			System.out.println("---------------------------------------------------");
			System.out.printf("Post ID      : %d%n", post.getPostId());
			System.out.printf("User         : %s%n", username);
			System.out.printf("Posted at    : %s%n", post.getTimestamp());
			System.out.println("---------------------------------------------------");
			System.out.println("Content:");
			System.out.println(post.getContent());
			System.out.println("---------------------------------------------------");
			System.out.printf("Likes        : %d%n",
					(likeDAO.getAllLikes(post.getPostId()) == null ? 0 : likeDAO.getAllLikes(post.getPostId()).size()));
			System.out.printf("Comments     : %d%n%n", (commentDAO.getAllComments(post.getPostId()) == null ? 0
					: commentDAO.getAllComments(post.getPostId()).size()));
		} catch (Exception e) {
			System.out.println("Error : " + e.getMessage());
		}
	}

	public void likePost(User user, Post post) {

		boolean liked = false;
		if (likeDAO.likedAlready(post.getPostId(), user.getUserId())) {
			liked = true;
		}
		while (true) {
			try {
				if (liked) {
					System.out.println("Do you want to unlike the post.");
				} else {
					System.out.println("Do you want to like the post.");
				}
				System.out.print("1.Yes\n");
				System.out.print("2.No");
				int choice = Integer.parseInt(sc.nextLine());
				if (choice != 1 && choice != 2) {
					throw new Exception("Enter a valid option.");
				}
				if (choice == 1) {
					if (liked) {
						boolean unlike=likeDAO.removeLike(post.getPostId(), user.getUserId());
						if(unlike) {
							System.out.println("Post unliked succesfully!");
							liked = false;							
						}else {
							System.out.println("Failed to like.");														
						}
					} else {
						boolean like=likeDAO.addLike(post.getPostId(), user.getUserId());
						if(like) {
							System.out.println("Post liked succesfully!");
							liked = true;							
						}else {
							System.out.println("Failed to like.");							
						}
					}
				}
				break;
			} catch (NumberFormatException e) {
				System.out.println("Enter a valid number.");
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void viewLikes(Post post) {
		while (true) {
			try {
				List<Like> likedUsers = likeDAO.getAllLikes(post.getPostId());
				int totalLikes = likedUsers.size();

				System.out.println("Total Likes: " + totalLikes);

				if (totalLikes == 0) {
					System.out.println("No likes yet on this post.\n");
					break;
				}

				System.out.println("Do you want to view all users who liked this post?");
				System.out.print("1. Yes\n");
				System.out.print("2. No\n");

				int choice = Integer.parseInt(sc.nextLine());
				if (choice != 1 && choice != 2) {
					throw new Exception("Enter a valid option.");
				}

				if (choice == 1) {
					System.out.println("\nUsers who liked this post:");
					for (Like like : likedUsers) {
						String username = userDAO.getUsername(like.getUserId());
						System.out.println("- " + username);
					}
					System.out.println();
				}
				break;
			} catch (NumberFormatException e) {
				System.out.println("Enter a valid number.");
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void sharePost(User user, Post post) {

		String receiverUsername = null;
		while (true) {
			try {
				System.out.print("Enter the receiver username: ");
				receiverUsername = sc.nextLine();
				if (InputHandling.inputHelper(receiverUsername)) {
					return;
				}
				if (receiverUsername.isEmpty()) {
					throw new Exception("Username cannot be empty.");
				}
				if (!userDAO.userExists(receiverUsername)) {
					throw new Exception("User not found.");
				}
				if (receiverUsername.equals(user.getUsername())) {
					throw new Exception("You cannot share the post with yourself!");
				}

				User receiver = userDAO.getUserByName(receiverUsername);
				System.out.println("Do you want to share this post with " + receiverUsername + "?");
				System.out.print("1. Yes\n");
				System.out.print("2. No\n");

				int choice = Integer.parseInt(sc.nextLine());
				if (choice != 1 && choice != 2) {
					throw new Exception("Enter a valid option.");
				}
				if (choice == 1) {
					long receiverId = receiver.getUserId();

					if (!messageDAO.chatExists(user.getUserId(), receiverId)) {
						System.out.println("New chat created with " + receiverUsername + ".");
					}

					String sharedContent = "Shared Post from " + user.getUsername() + "\n\n" + post.getContent()
							+ "\n(Original Post ID: " + post.getPostId() + ")\n";
					Message message = new Message(user.getUserId(), receiverId, sharedContent);
					messageDAO.newMessage(message);

					System.out.println("Post shared successfully with " + receiverUsername + "!");
				}
				break;
			} catch (NumberFormatException e) {
				System.out.println("Enter a valid number.");
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void deletePost(User user, Post post) {
		while (true) {
			try {
				System.out.println("Do you want to delete this post?");
				System.out.print("1.Yes\n");
				System.out.print("2.No");
				int choice = Integer.parseInt(sc.nextLine());
				if (choice != 1 && choice != 2) {
					throw new Exception("Enter a valid option.");
				}
				if (choice == 1) {
					boolean deleted = postDAO.deletePost(post.getPostId());
					if (deleted) {
						System.out.println("Post deleted successfully!");
					} else {
						System.out.println("Failed to delete post.");
					}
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
