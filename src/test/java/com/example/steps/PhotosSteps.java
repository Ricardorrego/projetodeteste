package com.example.steps;

import com.example.assertions.ResponseAssertions;
import com.example.context.ScenarioContext;
import com.example.services.PhotosService;
import com.example.support.PayloadLoader;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PhotosSteps {
    private final PhotosService photosService;
    private final ScenarioContext scenarioContext;

    public PhotosSteps(PhotosService photosService, ScenarioContext scenarioContext) {
        this.photosService = photosService;
        this.scenarioContext = scenarioContext;
    }

    @When("eu listo todas as fotos")
    public void listarFotos() {
        scenarioContext.setResponse(photosService.list(scenarioContext.request()));
    }

    @When("eu consulto a foto de id {int}")
    public void consultarFotoPorId(int photoId) {
        scenarioContext.setResponse(photosService.getById(scenarioContext.request(), photoId));
    }

    @When("eu filtro fotos pelo album {int}")
    public void filtrarFotosPorAlbum(int albumId) {
        scenarioContext.setResponse(photosService.getByAlbumId(scenarioContext.request(), albumId));
    }

    @When("eu listo fotos do album {int}")
    public void listarFotosDoAlbum(int albumId) {
        scenarioContext.setResponse(photosService.listByAlbumId(scenarioContext.request(), albumId));
    }

    @When("eu crio uma foto com o payload {string}")
    public void criarFoto(String payloadFile) {
        scenarioContext.setPayloadFile(payloadFile);
        scenarioContext.setResponse(photosService.create(scenarioContext.request(), PayloadLoader.load(payloadFile)));
    }

    @When("eu atualizo a foto de id {int} com o payload {string}")
    public void atualizarFoto(int photoId, String payloadFile) {
        scenarioContext.setPayloadFile(payloadFile);
        scenarioContext.setResponse(photosService.update(scenarioContext.request(), photoId, PayloadLoader.load(payloadFile)));
    }

    @When("eu atualizo parcialmente a foto de id {int} com o payload {string}")
    public void atualizarParcialmenteFoto(int photoId, String payloadFile) {
        scenarioContext.setPayloadFile(payloadFile);
        scenarioContext.setResponse(photosService.patch(scenarioContext.request(), photoId, PayloadLoader.load(payloadFile)));
    }

    @When("eu removo a foto de id {int}")
    public void removerFoto(int photoId) {
        scenarioContext.setResponse(photosService.delete(scenarioContext.request(), photoId));
    }

    @Then("o corpo deve conter o albumId {int}")
    public void validarAlbumId(int albumId) {
        ResponseAssertions.hasAlbumId(scenarioContext.response(), albumId);
    }

    @Then("o corpo deve conter URLs validas")
    public void validarUrlsDaFoto() {
        ResponseAssertions.hasValidPhotoUrls(scenarioContext.response());
    }

    @Then("a foto deve respeitar o modelo tipado")
    public void validarModeloDaFoto() {
        ResponseAssertions.hasValidPhotoModel(scenarioContext.response());
    }

    @Then("o corpo deve respeitar o schema {string}")
    public void validarSchema(String schema) {
        ResponseAssertions.matchesSchema(scenarioContext.response(), schema);
    }

    @Then("o corpo deve conter pelo menos {int} itens")
    public void validarQuantidadeMinimaDeItens(int quantidade) {
        ResponseAssertions.hasAtLeastItems(scenarioContext.response(), quantidade);
    }

    @Then("a lista nao deve conter IDs duplicados")
    public void validarIdsUnicos() {
        ResponseAssertions.hasUniqueIds(scenarioContext.response());
    }

    @Then("todos os itens devem ter o albumId {int}")
    public void validarAlbumDosItens(int albumId) {
        ResponseAssertions.allItemsHaveAlbumId(scenarioContext.response(), albumId);
    }
}