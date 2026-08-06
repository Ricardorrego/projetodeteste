package com.example.services;

import com.example.client.ApiClient;
import com.example.context.ScenarioContext;
import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.getRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.urlEqualTo;
import static org.junit.jupiter.api.Assertions.assertEquals;

class TodosServiceTest {
    @RegisterExtension
    static WireMockExtension wireMock = WireMockExtension.newInstance().options(
        com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig().dynamicPort()
    ).build();

    @Test
    void deveConsultarTarefaPorId() {
        wireMock.stubFor(get(urlEqualTo("/todos/1"))
            .willReturn(aResponse().withStatus(200).withBody("{\"id\":1}")));

        Response response = service().getById(request(), 1);

        assertEquals(200, response.statusCode());
        wireMock.verify(getRequestedFor(urlEqualTo("/todos/1")));
    }

    private TodosService service() {
        return new TodosService(client());
    }

    private RequestSpecification request() {
        return client().createRequest();
    }

    private ApiClient client() {
        return ApiClient.forBaseUrl(new ScenarioContext(), wireMock.baseUrl());
    }
}