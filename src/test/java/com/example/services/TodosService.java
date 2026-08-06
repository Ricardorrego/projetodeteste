package com.example.services;

import com.example.client.ApiClient;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TodosService {
    private static final String TODOS_PATH = "/todos";
    private final ApiClient apiClient;

    public TodosService(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public Response getById(RequestSpecification request, int todoId) {
        return apiClient.get(request, TODOS_PATH + "/" + todoId);
    }
}