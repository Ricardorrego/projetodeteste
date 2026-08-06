package com.example.support;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public final class PayloadLoader {
    private PayloadLoader() {
    }

    public static String load(String fileName) {
        String resourcePath = "payloads/" + fileName;

        try (InputStream input = PayloadLoader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (input == null) {
                throw new IllegalArgumentException("Payload nao encontrado: " + resourcePath);
            }

            return new String(input.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException exception) {
            throw new IllegalStateException("Nao foi possivel carregar o payload: " + resourcePath, exception);
        }
    }
}