@todos @smoke
Feature: Consultar tarefas da API publica
  Como usuário da API
  Quero consultar tarefas publicas
  Para validar o funcionamento do recurso todos

  Scenario: Consultar uma tarefa existente
    Given que a API esta disponivel
    When eu faco uma requisicao GET para "/todos/1"
    Then o status code deve ser 200
    And o corpo deve conter o id 1