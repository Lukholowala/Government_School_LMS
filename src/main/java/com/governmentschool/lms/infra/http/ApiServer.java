package com.governmentschool.lms.infra.http;

import com.governmentschool.lms.web.Json;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.concurrent.Executors;

public final class ApiServer {

    private final HttpServer server;

    public ApiServer(String host, int port, ApiRouter router) throws IOException {
        this.server = HttpServer.create(new InetSocketAddress(host, port), 0);
        this.server.createContext("/api", exchange -> {
            try {
                if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                    Json.empty(exchange, 204);
                    return;
                }
                router.handle(exchange);
            } catch (Exception ex) {
                Json.write(exchange, 500, new org.bson.Document("error", ex.getMessage() == null ? "Internal server error" : ex.getMessage()));
            }
        });
        this.server.setExecutor(Executors.newCachedThreadPool());
    }

    public void start() {
        server.start();
    }

    public void stop() {
        server.stop(0);
    }
}

