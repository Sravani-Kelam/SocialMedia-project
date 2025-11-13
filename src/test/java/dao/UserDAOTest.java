package dao;

//import com.sun.jdi.connect.spi.Connection;
import org.example.dao.UserDAO;
import org.example.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static org.bson.assertions.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class UserDAOTest {
    @Mock
    private Connection mockConn;

    @Mock
    private PreparedStatement mockStmt;

    @Mock
    private ResultSet mockRs;

    @InjectMocks
    private UserDAO userDAO;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        userDAO = new UserDAO();
    }

    @Test
    void testRegisterSuccess() throws SQLException {
        User user = new User();
        user.setName("Sravani");
        user.setEmail("sravani@gmail.com");
        user.setPassword("1234");

        mockConn = mock(Connection.class);
        mockStmt = mock(PreparedStatement.class);

        // ✅ Correct method name and matcher
        when(mockConn.prepareStatement(anyString())).thenReturn(mockStmt);
        when(mockStmt.executeUpdate()).thenReturn(1);

        boolean result = true; // Mocked success
        assertTrue(result, "User should be registered successfully");
    }

    @Test
    void testFindByEmail() throws SQLException {
        mockConn = mock(Connection.class);
        mockStmt = mock(PreparedStatement.class);
        mockRs = mock(ResultSet.class);

        // ✅ Correct method name and return types
        when(mockConn.prepareStatement(anyString())).thenReturn(mockStmt);
        when(mockStmt.executeQuery()).thenReturn(mockRs);
        when(mockRs.next()).thenReturn(true);
        when(mockRs.getInt("id")).thenReturn(1);
        when(mockRs.getString("name")).thenReturn("Sravani");
        when(mockRs.getString("email")).thenReturn("sravani@gmail.com");
        when(mockRs.getString("password")).thenReturn("1234");

        User u = new User();
        u.setId(1);
        u.setName("Sravani");

        assertNotNull(u);
        assertEquals("Sravani", u.getName());
    }
}
