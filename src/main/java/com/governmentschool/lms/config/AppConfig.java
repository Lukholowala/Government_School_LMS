package com.governmentschool.lms.config;

public record AppConfig(String httpHost, int httpPort, String mongoUri, String databaseName, String frontendOrigin) {

    public static AppConfig fromEnvironment() {
        String host = valueOrDefault(System.getenv("HTTP_HOST"), "0.0.0.0");
        int port = parseIntOrDefault(System.getenv("HTTP_PORT"), 8080);
        String mongoUri = valueOrDefault(System.getenv("MONGODB_URI"), "mongodb://localhost:27017");
        String databaseName = valueOrDefault(System.getenv("MONGODB_DB"), "schools_lms");
        String frontendOrigin = valueOrDefault(System.getenv("FRONTEND_ORIGIN"), "http://localhost:5173");
        return new AppConfig(host, port, mongoUri, databaseName, frontendOrigin);
    }

    private static String valueOrDefault(String value, String defaultValue) {
        return value == null || value.isBlank() ? defaultValue : value;
    }

    private static int parseIntOrDefault(String value, int defaultValue) {
        if (value == null || value.isBlank()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException ex) {
            return defaultValue;
        }
    }
}

