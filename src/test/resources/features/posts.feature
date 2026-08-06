@posts @regressao
Feature: Gerenciar publicacoes da API configurada
  Como usuario da API
  Quero criar, atualizar e remover publicacoes na API configurada
  Para validar o funcionamento do recurso posts

  Scenario: Criar uma publicacao
    Given que a API esta disponivel
    When eu crio uma publicacao com o payload "post-create.json"
    Then o status code deve ser 201
    And o corpo deve conter o titulo "foo"
    And a publicacao deve respeitar o modelo tipado com titulo "foo"

  Scenario: Atualizar uma publicacao
    Given que a API esta disponivel
    When eu atualizo a publicacao de id 1 com o payload "post-update.json"
    Then o status code deve ser 200
    And o corpo deve conter o titulo "titulo atualizado"
    And a publicacao deve respeitar o modelo tipado com titulo "titulo atualizado"

  Scenario: Remover uma publicacao
    Given que a API esta disponivel
    When eu removo a publicacao de id 1
    Then o status code deve ser 200