package service;

import org.example.service.CommentService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class CommentServiceTest {

    @Test
    void testAddComment() {
        CommentService service = new CommentService();
        assertDoesNotThrow(() -> service.addComment(1, "p1", "Nice work!"));
    }
}
