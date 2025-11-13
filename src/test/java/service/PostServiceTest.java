package service;

import org.example.service.PostService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class PostServiceTest {
    @Test
    void testCreatePost() {
        PostService service = new PostService();
        assertDoesNotThrow(() -> service.create(1, "New post from test"));
    }
}
