package service;


public class CommentService {

 /*   public static Map<Long, Comment> comments = new HashMap<>();

    public void editComment(Comment comment, String newContent) throws Exception {
        if (comment == null) {
            throw new Exception("Comment not found.");
        }
        if (newContent == null || newContent.trim().isEmpty()) {
            throw new Exception("Comment content cannot be empty.");
        }
        comment.setContent(newContent);
        comment.setTimestamp(LocalDateTime.now());
    }
    public void deleteComment(User user, Post post, Comment comment) throws Exception {
        if (user == null) {
            throw new Exception("User cannot be null.");
        }
        if (post == null) {
            throw new Exception("Post cannot be null.");
        }
        if (comment == null) {
            throw new Exception("Comment not found.");
        }
        if (!post.getComments().contains(comment.getCommentId())) {
            throw new Exception("Comment does not exist in the given post.");
        }

        post.getComments().remove(comment.getCommentId());
        comments.remove(comment.getCommentId());
    }

  
    public List<Long> getAllComments(Post post) throws Exception {
        if (post == null) {
            throw new Exception("Post cannot be null.");
        }
        return post.getComments();
    }

    public Comment getCommentById(long commentId) throws Exception {
        Comment comment = comments.get(commentId);
        if (comment == null) {
            throw new Exception("Comment with ID " + commentId + " not found.");
        }
        return comment;
    }
    */
}
