package com.example;

import com.example.api.UserHandler;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

public class MainServer {
    public static void main(String[] args) throws Exception {

        // Test DB connection
        System.out.println("Testing database connection...");
        com.example.db.DBConnection.testConnection();

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/api/register", new UserHandler());

        server.setExecutor(null);
        server.start();

        System.out.println("=================================");
        System.out.println("Server started successfully!");
        System.out.println("URL: http://localhost:8080");
        System.out.println("API: http://localhost:8080/api/register");
        System.out.println("=================================");
    }
}
