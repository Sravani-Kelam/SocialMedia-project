package config;

import com.mongodb.client.MongoDatabase;
import org.example.config.MongoConnection;
import org.junit.jupiter.api.Test;

import static org.bson.assertions.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MongodbConnectionTest {


    @Test
    void testGetDatabase() {
        MongoDatabase db = MongoConnection.getDatabase();
        assertNotNull(db);
        assertEquals("socialmedia", db.getName());
    }
}
