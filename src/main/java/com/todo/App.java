package com.todo;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;

import java.util.ArrayList;
import java.util.List;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class App {

    static List<String> tasks = new ArrayList<>();

    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/add", (HttpExchange exchange) -> {
            String query = exchange.getRequestURI().getQuery();
            String task = query.split("=")[1];

            tasks.add(task);
            String response = "Task Added: " + task;

            exchange.sendResponseHeaders(200, response.length());
            exchange.getResponseBody().write(response.getBytes());
            exchange.getResponseBody().close();
        });

        server.createContext("/list", (HttpExchange exchange) -> {
            String response = String.join(", ", tasks);
            exchange.sendResponseHeaders(200, response.length());
            exchange.getResponseBody().write(response.getBytes());
            exchange.getResponseBody().close();
        });

        System.out.println("Server running on 8080");
        server.start();
    }
}
