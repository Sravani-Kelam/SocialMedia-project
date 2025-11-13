package org.example.service;

import org.example.dao.LikeDAO;
import org.example.model.Like;

public class LikeService {
    private LikeDAO dao = new LikeDAO();

    public void addLike(int userId, String postId) {
        Like l = new Like();
        l.setUserId(userId);
        l.setPostId(postId);
        dao.save(l);
    }
}
