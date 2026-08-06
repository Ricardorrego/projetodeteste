package com.example.services;

import com.example.client.ApiClient;
import com.example.context.ScenarioContext;
import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.equalToJson;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.getRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.post;
import static com.github.tomakehurst.wiremock.client.WireMock.postRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.put;
import static com.github.tomakehurst.wiremock.client.WireMock.putRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.urlEqualTo;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PhotosServiceTest {
    @RegisterExtension
    static WireMockExtension wireMock = WireMockExtension.newInstance().options(
        com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig().dynamicPort()
    ).build();

    @Test
    void deveConsultarFotoPorId() {
        PhotosService service = service();
        wireMock.stubFor(get(urlEqualTo("/photos/1"))
            .willReturn(aResponse().withStatus(200).withBody("{\"id\":1}")));

        Response response = service.getById(request(service), 1);

        assertEquals(200, response.statusCode());
        wireMock.verify(getRequestedFor(urlEqualTo("/photos/1")));
    }

    @Test
    void deveCriarFotoComPayload() {
        PhotosService service = service();
        String payload = "{\"albumId\":1,\"title\":\"nova foto\"}";
        wireMock.stubFor(post(urlEqualTo("/photos"))
            .willReturn(aResponse().withStatus(201).withBody("{\"id\":101}")));

        Response response = service.create(request(service), payload);

        assertEquals(201, response.statusCode());
        wireMock.verify(postRequestedFor(urlEqualTo("/photos")).withRequestBody(equalToJson(payload)));
    }

    @Test
    void deveAtualizarFotoComPayload() {
        PhotosService service = service();
        String payload = "{\"id\":1,\"title\":\"foto atualizada\"}";
        wireMock.stubFor(put(urlEqualTo("/photos/1"))
            .willReturn(aResponse().withStatus(200).withBody("{\"id\":1}")));

        Response response = service.update(request(service), 1, payload);

        assertEquals(200, response.statusCode());
        wireMock.verify(putRequestedFor(urlEqualTo("/photos/1")).withRequestBody(equalToJson(payload)));
    }

    private PhotosService service() {
        return new PhotosService(client());
    }

    private io.restassured.specification.RequestSpecification request(PhotosService service) {
        return client().createRequest();
    }

    private ApiClient client() {
        return ApiClient.forBaseUrl(new ScenarioContext(), wireMock.baseUrl());
    }
}