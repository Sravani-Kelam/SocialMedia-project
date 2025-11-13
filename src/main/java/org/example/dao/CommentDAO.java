package org.example.dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.example.config.DBConnection;
import org.example.config.MongoConnection;
import org.example.model.Comment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CommentDAO {
    private MongoCollection<Document> comments;

    public CommentDAO() {
        MongoDatabase db = MongoConnection.getDatabase();
        comments = db.getCollection("comments");
    }

    public void save(Comment c) {
        Document doc = new Document("userId", c.getUserId())
                .append("postId", c.getPostId())
                .append("text", c.getText())
                .append("timestamp", c.getTimestamp());
        comments.insertOne(doc);
    }
}
