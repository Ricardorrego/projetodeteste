package com.example.steps;

import com.example.config.ApiConfig;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.matchesPattern;

public class ApiSteps {
    private RequestSpecification request;
    private Response response;

    @Given("que a API esta disponivel")
    public void apiDisponivel() {
        request = given().filter(new AllureRestAssured()).baseUri(ApiConfig.baseUrl());
    }

        @When("eu faco uma requisicao GET para {string}")
    public void fazerRequisicaoGet(String path) {
        response = request.when().get(path);
    }

    @When("eu faco uma requisicao POST para {string} com o corpo:")
    public void fazerRequisicaoPost(String path, String corpo) {
        response = request.contentType("application/json").body(corpo).when().post(path);
    }

    @When("eu faco uma requisicao PUT para {string} com o corpo:")
    public void fazerRequisicaoPut(String path, String corpo) {
        response = request.contentType("application/json").body(corpo).when().put(path);
    }

    @When("eu faco uma requisicao PATCH para {string} com o corpo:")
    public void fazerRequisicaoPatch(String path, String corpo) {
        response = request.contentType("application/json").body(corpo).when().patch(path);
    }

    @When("eu faco uma requisicao DELETE para {string}")
    public void fazerRequisicaoDelete(String path) {
        response = request.when().delete(path);
    }

    @Then("o status code deve ser {int}")
    public void validarStatusCode(int statusCode) {
        response.then().statusCode(statusCode);
    }

    @Then("o corpo deve conter o id {int}")
    public void validarId(int id) {
        response.then().body("id", equalTo(id));
    }

    @Then("o corpo deve conter o albumId {int}")
    public void validarAlbumId(int albumId) {
        response.then().body("albumId", equalTo(albumId));
    }

    @Then("o corpo deve conter URLs validas")
    public void validarUrlsDaFoto() {
        response.then()
            .body("url", matchesPattern("^https?://.+"))
            .body("thumbnailUrl", matchesPattern("^https?://.+"));
    }

    @Then("o corpo deve respeitar o schema {string}")
    public void validarSchema(String schema) {
        response.then().body(matchesJsonSchemaInClasspath("schemas/" + schema));
    }

    @Then("o corpo deve conter pelo menos {int} itens")
    public void validarQuantidadeMinimaDeItens(int quantidade) {
        response.then().body("size()", greaterThanOrEqualTo(quantidade));
    }

    @Then("a lista nao deve conter IDs duplicados")
    public void validarIdsUnicos() {
        List<Integer> ids = response.jsonPath().getList("id");
        assertEquals(ids.size(), new HashSet<>(ids).size(), "A lista possui IDs duplicados");
    }

    @Then("todos os itens devem ter o albumId {int}")
    public void validarAlbumDosItens(int albumId) {
        response.then().body("albumId", everyItem(equalTo(albumId)));
    }

    @Then("o corpo deve conter o titulo {string}")
    public void validarTitulo(String titulo) {
        response.then().body("title", equalTo(titulo));
    }
}
