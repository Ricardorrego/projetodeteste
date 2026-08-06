package com.example.services;

import com.example.client.ApiClient;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class PhotosService {
    private static final String PHOTOS_PATH = "/photos";
    private static final String ALBUMS_PATH = "/albums";
    private final ApiClient apiClient;

    public PhotosService(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public Response list(RequestSpecification request) {
        return apiClient.get(request, PHOTOS_PATH);
    }

    public Response getById(RequestSpecification request, int photoId) {
        return apiClient.get(request, photoPath(photoId));
    }

    public Response getByAlbumId(RequestSpecification request, int albumId) {
        return apiClient.get(request, PHOTOS_PATH + "?albumId=" + albumId);
    }

    public Response listByAlbumId(RequestSpecification request, int albumId) {
        return apiClient.get(request, ALBUMS_PATH + "/" + albumId + PHOTOS_PATH);
    }

    public Response create(RequestSpecification request, String body) {
        return apiClient.post(request, PHOTOS_PATH, body);
    }

    public Response update(RequestSpecification request, int photoId, String body) {
        return apiClient.put(request, photoPath(photoId), body);
    }

    public Response patch(RequestSpecification request, int photoId, String body) {
        return apiClient.patch(request, photoPath(photoId), body);
    }

    public Response delete(RequestSpecification request, int photoId) {
        return apiClient.delete(request, photoPath(photoId));
    }

    private String photoPath(int photoId) {
        return PHOTOS_PATH + "/" + photoId;
    }
}