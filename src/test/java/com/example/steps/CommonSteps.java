package com.example.steps;

import com.example.assertions.ResponseAssertions;
import com.example.config.ApiConfig;
import com.example.context.ScenarioContext;
import com.example.services.ApiService;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class CommonSteps {
    private final ApiService apiService;
    private final ScenarioContext scenarioContext;

    public CommonSteps(ApiService apiService, ScenarioContext scenarioContext) {
        this.apiService = apiService;
        this.scenarioContext = scenarioContext;
    }

    @Given("que a API esta disponivel")
    public void apiDisponivel() {
        scenarioContext.setRequest(apiService.createRequest());
    }

    @Then("o status code deve ser {int}")
    public void validarStatusCode(int statusCode) {
        ResponseAssertions.hasStatusCode(scenarioContext.response(), statusCode);
    }

    @Then("o tempo de resposta deve respeitar o limite configurado")
    public void validarTempoDeResposta() {
        ResponseAssertions.hasResponseTimeAtMost(scenarioContext.response(), ApiConfig.maxResponseTimeMilliseconds());
    }

    @Then("o corpo deve conter o id {int}")
    public void validarId(int id) {
        ResponseAssertions.hasId(scenarioContext.response(), id);
    }

    @Then("o corpo deve conter o titulo {string}")
    public void validarTitulo(String titulo) {
        ResponseAssertions.hasTitle(scenarioContext.response(), titulo);
    }
}