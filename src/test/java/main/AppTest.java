package main;

import org.example.main.App;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class AppTest {
    @Test
    void testMainRunsWithoutException() {
        assertDoesNotThrow(() -> App.main(new String[]{}));
    }
}
