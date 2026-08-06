# Modelo de projeto Java com RestAssured + Cucumber

Este projeto é um modelo mínimo para escrever e executar testes de API em Java usando RestAssured, JUnit 5 e Cucumber.

## Estrutura

- [pom.xml](pom.xml): configuração do Maven com as dependências do RestAssured, JUnit 5 e Cucumber.
- [src/test/resources/api.properties](src/test/resources/api.properties): URL, timeout, retries e limite de tempo da API configurada.
- [src/test/resources/features/todos.feature](src/test/resources/features/todos.feature): cenários do recurso `todos`.
- [src/test/resources/features/posts.feature](src/test/resources/features/posts.feature): cenários do recurso `posts`.
- [src/test/resources/features/photos.feature](src/test/resources/features/photos.feature): cenários do recurso `photos`.
- [src/test/java/com/example/client/ApiClient.java](src/test/java/com/example/client/ApiClient.java): cliente HTTP genérico da API.
- [src/test/java/com/example/context/ScenarioContext.java](src/test/java/com/example/context/ScenarioContext.java): estado isolado por cenário Cucumber.
- [src/test/java/com/example/assertions/ResponseAssertions.java](src/test/java/com/example/assertions/ResponseAssertions.java): validações reutilizáveis de resposta.
- [src/test/java/com/example/steps](src/test/java/com/example/steps): passos comuns e específicos de cada recurso.
- [src/test/java/com/example/CucumberTest.java](src/test/java/com/example/CucumberTest.java): suíte JUnit para executar os cenários.

## Requisitos

- JDK 11 ou superior
- Maven 3.8+

## Como executar

No terminal, na pasta do projeto:

```bash
mvn test
```

## Perfis de execução

```bash
# Cenários essenciais: todos e consulta de foto
mvn test -Psmoke

# Todos os cenários de Cucumber
mvn test -Pregressao

# Executa os testes e gera o relatório Allure único
mvn verify -Pallure
```

O relatório gerado pelo perfil `allure` fica em [evidencias/allure-report/index.html](evidencias/allure-report/index.html), com request e response visíveis no próprio arquivo.

## Integração contínua

O workflow [api-tests.yml](.github/workflows/api-tests.yml) executa automaticamente:

- O perfil `smoke` em pull requests.
- O perfil `regressao` em push para a branch `main`.
- A geração e publicação do `allure-report` como artefato do workflow de regressão.
