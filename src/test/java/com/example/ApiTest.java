package com.example;

import com.example.config.ApiConfig;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

class ApiTest {

    @Test
    void deveConsultarApiExterna() {
        RestAssured.baseURI = ApiConfig.baseUrl();

        given()
            .filter(new AllureRestAssured())
            .when()
            .get("/todos/1")
            .then()
            .statusCode(200)
            .body("id", equalTo(1));
    }
}
