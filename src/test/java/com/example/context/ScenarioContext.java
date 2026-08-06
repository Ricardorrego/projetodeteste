package com.example.context;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ScenarioContext {
    private RequestSpecification request;
    private Response response;
    private String payloadFile;
    private int requestAttempts;
    private long requestDurationMilliseconds;

    public void setRequest(RequestSpecification request) {
        this.request = request;
    }

    public RequestSpecification request() {
        if (request == null) {
            throw new IllegalStateException("A requisicao nao foi preparada para este cenario");
        }

        return request;
    }

    public void setResponse(Response response) {
        this.response = response;
    }

    public boolean hasResponse() {
        return response != null;
    }

    public Response response() {
        if (response == null) {
            throw new IllegalStateException("Nenhuma resposta foi recebida neste cenario");
        }

        return response;
    }

    public void setPayloadFile(String payloadFile) {
        this.payloadFile = payloadFile;
    }

    public String payloadFile() {
        return payloadFile;
    }

    public void setRequestMetrics(int requestAttempts, long requestDurationMilliseconds) {
        this.requestAttempts = requestAttempts;
        this.requestDurationMilliseconds = requestDurationMilliseconds;
    }

    public int requestAttempts() {
        return requestAttempts;
    }

    public long requestDurationMilliseconds() {
        return requestDurationMilliseconds;
    }
}