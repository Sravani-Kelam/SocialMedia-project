package org.example.service;

import org.example.dao.PostDAO;
import org.example.model.Post;

import java.time.LocalDateTime;

public class PostService {
    private PostDAO dao = new PostDAO();

    public void create(int userId, String content) {
        Post p = new Post();
        p.setUserId(userId);
        p.setContent(content);
        p.setTimestamp(LocalDateTime.now().toString());
        dao.save(p);
    }

    public void viewAll() {
        dao.getAll().forEach(p ->
                System.out.println("User " + p.getUserId() + ": " + p.getContent()));
    }
}
