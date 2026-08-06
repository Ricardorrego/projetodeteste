package com.example.client;

import com.example.config.ApiConfig;
import com.example.context.ScenarioContext;
import io.qameta.allure.Allure;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.function.Supplier;

import static io.restassured.RestAssured.given;

public class ApiClient {
    private final ScenarioContext scenarioContext;
    private final String baseUrl;

    public ApiClient(ScenarioContext scenarioContext) {
        this(scenarioContext, ApiConfig.baseUrl());
    }

    private ApiClient(ScenarioContext scenarioContext, String baseUrl) {
        this.scenarioContext = scenarioContext;
        this.baseUrl = baseUrl;
    }

    public static ApiClient forBaseUrl(ScenarioContext scenarioContext, String baseUrl) {
        return new ApiClient(scenarioContext, baseUrl);
    }

    public RequestSpecification createRequest() {
        return given()
            .filter(new AllureRestAssured())
            .baseUri(baseUrl)
            .config(RestAssuredConfig.config().httpClient(HttpClientConfig.httpClientConfig()
                .setParam("http.connection.timeout", ApiConfig.timeoutMilliseconds())
                .setParam("http.socket.timeout", ApiConfig.timeoutMilliseconds())
                .setParam("http.connection-manager.timeout", (long) ApiConfig.timeoutMilliseconds())));
    }

    public Response get(RequestSpecification request, String path) {
        return execute(() -> request.when().get(path));
    }

    public Response post(RequestSpecification request, String path, String body) {
        return execute(() -> request.contentType("application/json").body(body).when().post(path));
    }

    public Response put(RequestSpecification request, String path, String body) {
        return execute(() -> request.contentType("application/json").body(body).when().put(path));
    }

    public Response patch(RequestSpecification request, String path, String body) {
        return execute(() -> request.contentType("application/json").body(body).when().patch(path));
    }

    public Response delete(RequestSpecification request, String path) {
        return execute(() -> request.when().delete(path));
    }

    private Response execute(Supplier<Response> request) {
        long start = System.nanoTime();
        RuntimeException lastException = null;

        for (int attempt = 1; attempt <= ApiConfig.retryCount() + 1; attempt++) {
            try {
                Response response = request.get();
                if (!isTransientStatus(response.statusCode()) || attempt > ApiConfig.retryCount()) {
                    scenarioContext.setRequestMetrics(attempt, elapsedMilliseconds(start));
                    return response;
                }

                Allure.addAttachment("Tentativa HTTP", "text/plain", "Tentativa " + attempt
                    + " retornou HTTP " + response.statusCode() + "; nova tentativa imediata.", ".txt");
            } catch (RuntimeException exception) {
                lastException = exception;
                if (attempt > ApiConfig.retryCount()) {
                    scenarioContext.setRequestMetrics(attempt, elapsedMilliseconds(start));
                    throw exception;
                }

                Allure.addAttachment("Tentativa HTTP", "text/plain", "Tentativa " + attempt
                    + " falhou: " + exception.getClass().getSimpleName() + "; nova tentativa imediata.", ".txt");
            }
        }

        throw lastException;
    }

    private boolean isTransientStatus(int statusCode) {
        return statusCode == 429 || statusCode >= 500;
    }

    private long elapsedMilliseconds(long start) {
        return (System.nanoTime() - start) / 1_000_000;
    }
}