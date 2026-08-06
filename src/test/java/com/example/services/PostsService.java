package com.example.services;

import com.example.client.ApiClient;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class PostsService {
    private static final String POSTS_PATH = "/posts";
    private final ApiClient apiClient;

    public PostsService(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public Response create(RequestSpecification request, String body) {
        return apiClient.post(request, POSTS_PATH, body);
    }

    public Response update(RequestSpecification request, int postId, String body) {
        return apiClient.put(request, postPath(postId), body);
    }

    public Response delete(RequestSpecification request, int postId) {
        return apiClient.delete(request, postPath(postId));
    }

    private String postPath(int postId) {
        return POSTS_PATH + "/" + postId;
    }
}