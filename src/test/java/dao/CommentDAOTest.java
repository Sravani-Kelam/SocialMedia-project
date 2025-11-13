package dao;

import org.example.dao.CommentDAO;
import org.example.model.Comment;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class CommentDAOTest {
    private CommentDAO dao;

    @BeforeEach
    void setup() {
        dao = new CommentDAO();
    }

    @Test
    void testSaveComment() {
        Comment c = new Comment();
        c.setUserId(1);
        c.setPostId("p1");
        c.setText("Nice post!");
        c.setTimestamp("2025-11-11");

        assertDoesNotThrow(() -> dao.save(c));
    }
}
