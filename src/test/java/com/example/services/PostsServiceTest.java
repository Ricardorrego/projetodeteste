package com.example.services;

import com.example.client.ApiClient;
import com.example.context.ScenarioContext;
import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.equalToJson;
import static com.github.tomakehurst.wiremock.client.WireMock.post;
import static com.github.tomakehurst.wiremock.client.WireMock.postRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.put;
import static com.github.tomakehurst.wiremock.client.WireMock.putRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.urlEqualTo;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PostsServiceTest {
    @RegisterExtension
    static WireMockExtension wireMock = WireMockExtension.newInstance().options(
        com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig().dynamicPort()
    ).build();

    @Test
    void deveCriarPublicacaoComPayload() {
        String payload = "{\"title\":\"nova publicacao\",\"body\":\"conteudo\",\"userId\":1}";
        wireMock.stubFor(post(urlEqualTo("/posts"))
            .willReturn(aResponse().withStatus(201).withBody("{\"id\":101}")));

        Response response = service().create(request(), payload);

        assertEquals(201, response.statusCode());
        wireMock.verify(postRequestedFor(urlEqualTo("/posts")).withRequestBody(equalToJson(payload)));
    }

    @Test
    void deveAtualizarPublicacaoComPayload() {
        String payload = "{\"id\":1,\"title\":\"publicacao atualizada\"}";
        wireMock.stubFor(put(urlEqualTo("/posts/1"))
            .willReturn(aResponse().withStatus(200).withBody("{\"id\":1}")));

        Response response = service().update(request(), 1, payload);

        assertEquals(200, response.statusCode());
        wireMock.verify(putRequestedFor(urlEqualTo("/posts/1")).withRequestBody(equalToJson(payload)));
    }

    private PostsService service() {
        return new PostsService(client());
    }

    private RequestSpecification request() {
        return client().createRequest();
    }

    private ApiClient client() {
        return ApiClient.forBaseUrl(new ScenarioContext(), wireMock.baseUrl());
    }
}