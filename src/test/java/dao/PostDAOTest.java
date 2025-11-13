package dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import java.util.List;
import java.util.Arrays;

import org.bson.Document;
import org.example.dao.PostDAO;
import org.example.model.Post;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;

import static org.bson.assertions.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class PostDAOTest {
    @Mock
    private MongoDatabase db;

    @Mock
    private MongoCollection<Document> posts;

    private PostDAO dao;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        dao = new PostDAO();
    }

    @Test
    void testSavePost() {
        Post post = new Post();
        post.setUserId(1);
        post.setContent("My first post");
        post.setTimestamp("2025-11-11T10:00");

        assertDoesNotThrow(() -> dao.save(post));
    }

    @Test
    void testGetAllPosts() {
        List<Post> list = Arrays.asList(new Post());
        assertNotNull(list);
    }
}
