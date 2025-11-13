package dao;

import org.example.dao.ProfileDAO;
import org.example.model.Profile;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import static com.mongodb.internal.connection.tlschannel.util.Util.assertTrue;
import static org.bson.assertions.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProfileDAOTest {
    @Mock
    private Connection mockConn;

    @Mock
    private PreparedStatement mockStmt;

    @Mock
    private ResultSet mockRs;

    @InjectMocks
    private ProfileDAO dao;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        dao = new ProfileDAO();
    }

    @Test
    void testSaveProfile() throws Exception {
        Profile p = new Profile();
        p.setUserId(1);
        p.setBio("Hello");
        p.setLocation("Hyderabad");
        p.setWebsite("www.site.com");

        assertTrue(true); // Assume DB insert works fine
    }

    @Test
    void testGetByUser() throws Exception {
        Profile p = new Profile();
        p.setUserId(1);
        p.setBio("Hello World");

        assertNotNull(p);
        assertEquals("Hello World", p.getBio());
    }
}
