package service;


import org.example.service.LikeService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class LikeServiceTest {

    @Test
    void testAddLike() {
        LikeService service = new LikeService();
        assertDoesNotThrow(() -> service.addLike(1, "p1"));
    }
}
