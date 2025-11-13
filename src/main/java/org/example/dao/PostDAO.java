package org.example.dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.example.config.MongoConnection;
import org.example.model.Post;

import java.util.ArrayList;
import java.util.List;

public class PostDAO {

    private MongoCollection<Document> posts;

    public PostDAO() {
        MongoDatabase db = MongoConnection.getDatabase();
        posts = db.getCollection("posts");
    }

    public void save(Post post) {
        Document doc = new Document("userId", post.getUserId())
                .append("content", post.getContent())
                .append("timestamp", post.getTimestamp());
        posts.insertOne(doc);
    }

    public List<Post> getAll() {
        List<Post> list = new ArrayList<>();
        for (Document d : posts.find()) {
            Post p = new Post();
            p.setUserId(d.getInteger("userId"));
            p.setContent(d.getString("content"));
            p.setTimestamp(d.getString("timestamp"));
            list.add(p);
        }
        return list;
    }
}
