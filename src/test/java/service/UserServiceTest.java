package service;

import org.example.dao.UserDAO;
import org.example.model.User;
import org.example.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

public class UserServiceTest {
    private UserDAO mockDao;
    private UserService service;

    @BeforeEach
    void setUp() {
        mockDao = Mockito.mock(UserDAO.class);
        service = new UserService();
    }

    @Test
    void testRegisterUser() {
        User user = new User();
        user.setEmail("mock@gmail.com");
        user.setPassword("1234");

        when(mockDao.register(user)).thenReturn(true);
        service.register("Sravani", "mock@gmail.com", "1234");
        verify(mockDao, never()).findByEmail(anyString());
    }
}
