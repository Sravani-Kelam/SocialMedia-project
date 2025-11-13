package config;

import org.example.config.DBConnection;
import org.junit.jupiter.api.Test;

import java.sql.Connection;

import static org.bson.assertions.Assertions.assertNotNull;

public class DBConnectionTest {


    @Test
    void testGetInstance() {
        Connection conn = DBConnection.getInstance();
        assertNotNull(conn);
    }
}
