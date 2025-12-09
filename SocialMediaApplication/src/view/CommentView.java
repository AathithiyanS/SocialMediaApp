package view;

import java.util.*;

import dao.CommentDAO;
import dao.UserDAO;
import model.*;
import utils.InputHandling;
import utils.Validator;

public class CommentView {
	private Scanner sc = new Scanner(System.in);
	private UserDAO userDAO=new UserDAO();
	private CommentDAO commentDAO=new CommentDAO();
	     
	public void createComment(User user, Post post) {
		if(user==null) {
			System.out.println("User is null");						
		}
		String content = null;
		while (true) {
			try {
				System.out.println("Enter your comment: ");
				content = sc.nextLine();
				if (InputHandling.inputHelper(content)) {
					return;
				}
				if (!Validator.isValidContent(content)) {
					throw new Exception("Comment cannot be empty.");
				}

				Comment comment = new Comment(post.getPostId(),user.getUserId(), content);
				boolean created=commentDAO.createComment(comment);
				if(created) {
					System.out.println("Comment created successfully!");
					viewComment(comment);
				}else {
					System.out.println("Failed to comment.");					
				}
				
				break;
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void viewAllComments(User user, Post post) {
		
		try {
			List<Comment> comments = commentDAO.getAllComments(post.getPostId());
			System.out.println("\nTotal comments: " + comments.size());

			if (comments.isEmpty()) {
				System.out.println("No comments yet on this post.\n");
				SocialMediaApp.socialMediaApp.commentMenu(user, post);
			} else {
				for (Comment c : comments) {
                     viewComment(c);
				}
				SocialMediaApp.socialMediaApp.commentMenu(user, post);
			}
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
	}

	public void viewComment(Comment comment) {
		
	    try {
	        if (comment == null) {
	            System.out.println("No comment to display.\n");
	            return;
	        }
	        System.out.println("------------------------------------");
	        System.out.printf("Comment ID   : %d%n", comment.getCommentId());
	        System.out.printf("User         : %s%n", userDAO.getUsername(comment.getUserId()));
	        System.out.println("------------------------------------");
	        System.out.println("Comment      : "+ comment.getContent());
	        System.out.println("------------------------------------");
	        System.out.printf("Commented at : %s%n", comment.getTimestamp());
	        System.out.println("------------------------------------\n");

	    } catch (Exception e) {
	        System.out.println("Error: " + e.getMessage());
	    }
	}


	public void editComment(User user, Post post) {
		
		if (commentDAO.getAllComments(post.getPostId()).isEmpty()) {
			System.out.println("No comments available to edit.\n");
			return;
		}
		Comment comment = null;
		while (true) {
			try {
				System.out.print("Enter the Comment ID to edit: ");
				String input = sc.nextLine();
				if (InputHandling.inputHelper(input)) {
					return;
				}
				long editId = Long.parseLong(input);
				comment = commentDAO.getComment(editId);
				if (comment == null) {
					throw new Exception("No comment found with that ID.");
				}
				if (comment.getUserId() != user.getUserId()) {
					throw new Exception("You can only edit your own comments.");
				}
				break;
			} catch (NumberFormatException e) {
				System.out.println("Please enter a valid number for Comment ID.");
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}

		while (true) {
			try {
				System.out.println("Enter new comment content: ");
				String newContent = sc.nextLine();
				if (InputHandling.inputHelper(newContent)) {
					return;
				}
				if (!Validator.isValidContent(newContent)) {
					throw new Exception("Comment cannot be empty.");
				}

				boolean updated=commentDAO.updateComment(comment.getCommentId(), newContent);
				if(updated) {
					System.out.println("Comment edited successfully!");
					comment.setContent(newContent);
					viewComment(comment);
				}else {
					System.out.println("Failed to edit comment.");					
				}
				
				break;
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public void deleteComment(User user, Post post) {
		if (commentDAO.getAllComments(post.getPostId()).isEmpty()) {
			System.out.println("No comments available to delete.\n");
			return;
		}
		while (true) {
			try {
				System.out.print("Enter the Comment ID to delete: ");
				String input = sc.nextLine();
				if (InputHandling.inputHelper(input)) {
					return;
				}
				long commentId = Long.parseLong(input);
				Comment comment = commentDAO.getComment(commentId);
				if (comment == null) {
					System.out.println("No comment found with that ID.");
					continue;
				}
				if (comment.getUserId() != user.getUserId()) {
					throw new Exception("You can only delete your own comments.");
				}

				System.out.println("Do you want to delete this comment?");
				System.out.println("1. Yes");
				System.out.println("2. No");
				int choice = Integer.parseInt(sc.nextLine().trim());
				if (choice != 1 && choice != 2) {
					throw new Exception("Enter a valid option (1 or 2).");
				}

				if (choice == 1) {
					boolean deleted=commentDAO.deleteComment(comment.getCommentId());
					if(deleted) {
						System.out.println("Comment deleted successfully!");
					}else {
						System.out.println("Failed to delete comment.");						
					}
				} else {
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
