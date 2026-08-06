@todos @smoke
Feature: Consultar tarefas da API configurada
  Como usuário da API
  Quero consultar tarefas na API configurada
  Para validar o funcionamento do recurso todos

  Scenario: Consultar uma tarefa existente
    Given que a API esta disponivel
    When eu consulto a tarefa de id 1
    Then o status code deve ser 200
    And o corpo deve conter o id 1
    And a tarefa deve respeitar o modelo tipado com id 1