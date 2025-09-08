package com.hello.server;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoUtil {
    private static final String CONNECTION_STRING = "mongodb://localhost:27017";
    private static final String DB_NAME = "Khoahoc";

    public static MongoClient createClient() {
        return MongoClients.create(CONNECTION_STRING);
    }

    public static MongoDatabase getDatabase(MongoClient client) {
        return client.getDatabase(DB_NAME);
    }
}