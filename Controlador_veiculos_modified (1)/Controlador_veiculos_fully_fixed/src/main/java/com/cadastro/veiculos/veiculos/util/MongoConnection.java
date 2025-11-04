package com.cadastro.veiculos.veiculos.util;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoConnection {
    private static MongoConnection instance;
    private final MongoClient client;
    private final MongoDatabase database;

    private MongoConnection() {
        String uri = System.getenv().getOrDefault("MONGO_URI", "mongodb://localhost:27017");
        String dbName = System.getenv().getOrDefault("MONGO_DB", "uepn_veiculos");
        ConnectionString connString = new ConnectionString(uri);
        MongoClientSettings settings = MongoClientSettings.builder()
                .applyConnectionString(connString)
                .build();
        client = MongoClients.create(settings);
        database = client.getDatabase(dbName);
    }

    public static synchronized MongoConnection getInstance() {
        if (instance == null) instance = new MongoConnection();
        return instance;
    }

    public MongoDatabase getDatabase() {
        return database;
    }

    public void close() {
        client.close();
    }
}
