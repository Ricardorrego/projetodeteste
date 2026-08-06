package com.example.services;

import com.example.client.ApiClient;
import io.restassured.specification.RequestSpecification;

public class ApiService {
    private final ApiClient apiClient;

    public ApiService(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public RequestSpecification createRequest() {
        return apiClient.createRequest();
    }
}