package com.example.api;

import com.example.dao.UserDAO;
import com.example.model.User;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class UserHandler implements HttpHandler {

    private UserDAO userDAO = new UserDAO();

    @Override
    public void handle(HttpExchange exchange) throws IOException {

        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "POST, OPTIONS");
        exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");

        if ("OPTIONS".equals(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(204, -1);
            return;
        }

        if (!"POST".equals(exchange.getRequestMethod())) {
            sendResponse(exchange, 405, "Only POST allowed");
            return;
        }

        BufferedReader br = new BufferedReader(
                new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8));

        StringBuilder body = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            body.append(line);
        }

        String json = body.toString();

        String name = extractValue(json, "name");
        String email = extractValue(json, "email");
        String password = extractValue(json, "password");

        if (name == null || email == null || password == null) {
            sendResponse(exchange, 400, "Invalid input");
            return;
        }

        if (userDAO.emailExists(email)) {
            sendResponse(exchange, 400, "Email already exists");
            return;
        }

        User user = new User(name, email, password);
        boolean success = userDAO.registerUser(user);

        if (success) {
            sendResponse(exchange, 200, "Registration successful");
        } else {
            sendResponse(exchange, 500, "Registration failed");
        }
    }

    private void sendResponse(HttpExchange exchange, int status, String msg) throws IOException {
        byte[] response = msg.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(status, response.length);
        OutputStream os = exchange.getResponseBody();
        os.write(response);
        os.close();
    }

    private String extractValue(String json, String key) {
        try {
            String search = "\"" + key + "\":\"";
            int start = json.indexOf(search) + search.length();
            int end = json.indexOf("\"", start);
            return json.substring(start, end);
        } catch (Exception e) {
            return null;
        }
    }
}
