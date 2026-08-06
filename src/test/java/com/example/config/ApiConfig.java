package com.example.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ApiConfig {
    private static final String BASE_URL_PROPERTY = "api.base-url";
    private static final Properties PROPERTIES = loadProperties();

    private ApiConfig() {
    }

    public static String baseUrl() {
        return System.getProperty(BASE_URL_PROPERTY, PROPERTIES.getProperty(BASE_URL_PROPERTY));
    }

    private static Properties loadProperties() {
        Properties properties = new Properties();

        try (InputStream input = ApiConfig.class.getClassLoader().getResourceAsStream("api.properties")) {
            if (input == null) {
                throw new IllegalStateException("Arquivo api.properties nao encontrado");
            }

            properties.load(input);
            return properties;
        } catch (IOException exception) {
            throw new IllegalStateException("Nao foi possivel carregar api.properties", exception);
        }
    }
}