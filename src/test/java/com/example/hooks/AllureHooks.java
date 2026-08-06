package com.example.hooks;

import com.example.config.ApiConfig;
import com.example.context.ScenarioContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import io.restassured.response.Response;

import java.util.stream.Collectors;

public class AllureHooks {
    private final ScenarioContext scenarioContext;

    public AllureHooks(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
    }

    @Before
    public void registrarMetadados(Scenario scenario) {
        Allure.parameter("URL base", ApiConfig.baseUrl());
        Allure.parameter("Tags", scenario.getSourceTagNames().stream().sorted().collect(Collectors.joining(", ")));
    }

    @After
    public void registrarResumoDaResposta() {
        if (!scenarioContext.hasResponse()) {
            return;
        }

        Response response = scenarioContext.response();
        String resumo = String.format(
            "Status: %d%nTempo da resposta: %d ms%nTempo total: %d ms%nTentativas: %d%nPayload: %s",
            response.statusCode(),
            response.time(),
            scenarioContext.requestDurationMilliseconds(),
            scenarioContext.requestAttempts(),
            scenarioContext.payloadFile() == null ? "Nao aplicavel" : scenarioContext.payloadFile()
        );

        Allure.addAttachment("Resumo da resposta", "text/plain", resumo, ".txt");
    }
}