package com.example.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ApiConfig {
    private static final String BASE_URL_PROPERTY = "api.base-url";
    private static final String TIMEOUT_PROPERTY = "api.timeout-ms";
    private static final String RETRY_COUNT_PROPERTY = "api.retry-count";
    private static final String MAX_RESPONSE_TIME_PROPERTY = "api.max-response-time-ms";
    private static final Properties PROPERTIES = loadProperties();

    private ApiConfig() {
    }

    public static String baseUrl() {
        return System.getProperty(BASE_URL_PROPERTY, PROPERTIES.getProperty(BASE_URL_PROPERTY));
    }

    public static int timeoutMilliseconds() {
        return integerProperty(TIMEOUT_PROPERTY);
    }

    public static int retryCount() {
        return integerProperty(RETRY_COUNT_PROPERTY);
    }

    public static int maxResponseTimeMilliseconds() {
        return integerProperty(MAX_RESPONSE_TIME_PROPERTY);
    }

    private static int integerProperty(String propertyName) {
        String value = System.getProperty(propertyName, PROPERTIES.getProperty(propertyName));

        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException exception) {
            throw new IllegalStateException("Valor invalido para " + propertyName + ": " + value, exception);
        }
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