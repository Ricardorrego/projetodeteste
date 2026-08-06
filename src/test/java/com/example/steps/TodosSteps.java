package com.example.steps;

import com.example.context.ScenarioContext;
import com.example.services.TodosService;
import com.example.assertions.ResponseAssertions;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TodosSteps {
    private final TodosService todosService;
    private final ScenarioContext scenarioContext;

    public TodosSteps(TodosService todosService, ScenarioContext scenarioContext) {
        this.todosService = todosService;
        this.scenarioContext = scenarioContext;
    }

    @When("eu consulto a tarefa de id {int}")
    public void consultarTarefa(int todoId) {
        scenarioContext.setResponse(todosService.getById(scenarioContext.request(), todoId));
    }

    @Then("a tarefa deve respeitar o modelo tipado com id {int}")
    public void validarModeloDaTarefa(int id) {
        ResponseAssertions.hasValidTodoModel(scenarioContext.response(), id);
    }
}