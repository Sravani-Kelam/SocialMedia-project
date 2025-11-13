package dao;

import org.example.dao.LikeDAO;
import org.example.model.Like;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class LikeDAOTest {
    private LikeDAO dao;

    @BeforeEach
    void setup() {
        dao = new LikeDAO();
    }

    @Test
    void testSaveLike() {
        Like l = new Like();
        l.setUserId(1);
        l.setPostId("p1");
        assertDoesNotThrow(() -> dao.save(l));
    }
}
