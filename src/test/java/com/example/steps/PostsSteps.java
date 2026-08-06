package com.example.steps;

import com.example.context.ScenarioContext;
import com.example.services.PostsService;
import com.example.support.PayloadLoader;
import com.example.assertions.ResponseAssertions;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PostsSteps {
    private final PostsService postsService;
    private final ScenarioContext scenarioContext;

    public PostsSteps(PostsService postsService, ScenarioContext scenarioContext) {
        this.postsService = postsService;
        this.scenarioContext = scenarioContext;
    }

    @When("eu crio uma publicacao com o payload {string}")
    public void criarPublicacao(String payloadFile) {
        scenarioContext.setPayloadFile(payloadFile);
        scenarioContext.setResponse(postsService.create(scenarioContext.request(), PayloadLoader.load(payloadFile)));
    }

    @When("eu atualizo a publicacao de id {int} com o payload {string}")
    public void atualizarPublicacao(int postId, String payloadFile) {
        scenarioContext.setPayloadFile(payloadFile);
        scenarioContext.setResponse(postsService.update(scenarioContext.request(), postId, PayloadLoader.load(payloadFile)));
    }

    @When("eu removo a publicacao de id {int}")
    public void removerPublicacao(int postId) {
        scenarioContext.setResponse(postsService.delete(scenarioContext.request(), postId));
    }

    @Then("a publicacao deve respeitar o modelo tipado com titulo {string}")
    public void validarModeloDaPublicacao(String title) {
        ResponseAssertions.hasValidPostModel(scenarioContext.response(), title);
    }
}