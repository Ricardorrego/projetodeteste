package com.example.assertions;

import com.example.model.Photo;
import com.example.model.Post;
import com.example.model.Todo;
import io.qameta.allure.Allure;
import io.restassured.response.Response;

import java.util.HashSet;
import java.util.List;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.matchesPattern;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public final class ResponseAssertions {
    private ResponseAssertions() {
    }

    public static void hasStatusCode(Response response, int statusCode) {
        response.then().statusCode(statusCode);
    }

    public static void hasResponseTimeAtMost(Response response, int maxMilliseconds) {
        long responseTime = response.time();
        Allure.addAttachment("Validacao de performance", "text/plain",
            "Tempo de resposta: " + responseTime + " ms%nLimite configurado: " + maxMilliseconds + " ms", ".txt");
        assertTrue(responseTime <= maxMilliseconds,
            "Tempo de resposta excedeu o limite: " + responseTime + " ms > " + maxMilliseconds + " ms");
    }

    public static void hasId(Response response, int id) {
        response.then().body("id", equalTo(id));
    }

    public static void hasTitle(Response response, String title) {
        response.then().body("title", equalTo(title));
    }

    public static void hasAlbumId(Response response, int albumId) {
        response.then().body("albumId", equalTo(albumId));
    }

    public static void hasValidPhotoUrls(Response response) {
        response.then()
            .body("url", matchesPattern("^https?://.+"))
            .body("thumbnailUrl", matchesPattern("^https?://.+"));
    }

    public static void matchesSchema(Response response, String schema) {
        response.then().body(matchesJsonSchemaInClasspath("schemas/" + schema));
    }

    public static void hasAtLeastItems(Response response, int quantity) {
        response.then().body("size()", greaterThanOrEqualTo(quantity));
    }

    public static void hasUniqueIds(Response response) {
        List<Integer> ids = response.jsonPath().getList("id");
        assertEquals(ids.size(), new HashSet<>(ids).size(), "A lista possui IDs duplicados");
    }

    public static void allItemsHaveAlbumId(Response response, int albumId) {
        response.then().body("albumId", everyItem(equalTo(albumId)));
    }

    public static void hasValidPhotoModel(Response response) {
        Photo photo = response.jsonPath().getObject("", Photo.class);

        assertEquals(1, photo.getId(), "O ID da foto deve ser 1");
        assertEquals(1, photo.getAlbumId(), "O album da foto deve ser 1");
        assertNotNull(photo.getTitle(), "A foto deve ter titulo");
        assertNotNull(photo.getUrl(), "A foto deve ter URL");
        assertNotNull(photo.getThumbnailUrl(), "A foto deve ter URL de miniatura");
    }

    public static void hasValidPostModel(Response response, String expectedTitle) {
        Post post = response.jsonPath().getObject("", Post.class);

        assertEquals(expectedTitle, post.getTitle(), "O titulo da publicacao nao corresponde ao payload");
        assertNotNull(post.getBody(), "A publicacao deve ter corpo");
    }

    public static void hasValidTodoModel(Response response, int expectedId) {
        Todo todo = response.jsonPath().getObject("", Todo.class);

        assertEquals(expectedId, todo.getId(), "O ID da tarefa nao corresponde ao esperado");
        assertNotNull(todo.getTitle(), "A tarefa deve ter titulo");
        assertFalse(todo.getTitle().isBlank(), "O titulo da tarefa nao pode ser vazio");
    }
}