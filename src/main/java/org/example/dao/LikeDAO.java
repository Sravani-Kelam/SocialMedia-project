package org.example.dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.example.config.DBConnection;
import org.example.config.MongoConnection;
import org.example.model.Like;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class LikeDAO {
    private MongoCollection<Document> likes;

    public LikeDAO() {
        MongoDatabase db = MongoConnection.getDatabase();
        likes = db.getCollection("likes");
    }

    public void save(Like l) {
        Document doc = new Document("userId", l.getUserId())
                .append("postId", l.getPostId());
        likes.insertOne(doc);
    }
}
