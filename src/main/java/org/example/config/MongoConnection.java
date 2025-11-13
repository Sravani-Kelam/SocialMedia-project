package org.example.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoConnection {
    private static MongoDatabase db;

    public static MongoDatabase getDatabase() {
        if (db == null) {
            MongoClient client = MongoClients.create("mongodb://localhost:27017");
            db = client.getDatabase("socialmedia");
            System.out.println("MongoDB Connected");
        }
        return db;
    }

}
