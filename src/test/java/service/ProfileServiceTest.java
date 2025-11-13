package service;

import org.example.service.ProfileService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class ProfileServiceTest {

    @Test
    void testCreateProfile() {
        ProfileService service = new ProfileService();
        assertDoesNotThrow(() -> service.create(1, "Bio", "India", "www.test.com"));
    }
}
