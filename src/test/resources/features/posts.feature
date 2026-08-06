@posts @regressao
Feature: Gerenciar publicacoes da API publica
  Como usuario da API
  Quero criar, atualizar e remover publicacoes
  Para validar o funcionamento do recurso posts

  Scenario: Criar uma publicacao
    Given que a API esta disponivel
    When eu faco uma requisicao POST para "/posts" com o corpo:
      """
      {
        "title": "foo",
        "body": "bar",
        "userId": 1
      }
      """
    Then o status code deve ser 201
    And o corpo deve conter o titulo "foo"

  Scenario: Atualizar uma publicacao
    Given que a API esta disponivel
    When eu faco uma requisicao PUT para "/posts/1" com o corpo:
      """
      {
        "id": 1,
        "title": "titulo atualizado",
        "body": "conteudo atualizado",
        "userId": 1
      }
      """
    Then o status code deve ser 200
    And o corpo deve conter o titulo "titulo atualizado"

  Scenario: Remover uma publicacao
    Given que a API esta disponivel
    When eu faco uma requisicao DELETE para "/posts/1"
    Then o status code deve ser 200