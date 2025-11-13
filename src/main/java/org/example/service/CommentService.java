package org.example.service;

import org.example.dao.CommentDAO;
import org.example.model.Comment;

import java.time.LocalDateTime;

public class CommentService {
    private CommentDAO dao = new CommentDAO();

    public void addComment(int userId, String postId, String text) {
        Comment c = new Comment();
        c.setUserId(userId);
        c.setPostId(postId);
        c.setText(text);
        c.setTimestamp(LocalDateTime.now().toString());
        dao.save(c);
    }
}
