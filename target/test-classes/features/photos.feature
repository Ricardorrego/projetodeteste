@photos @regressao
Feature: Gerenciar fotos da API configurada
  Como usuario da API
  Quero consultar e manipular fotos na API configurada
  Para validar todos os fluxos disponiveis do recurso photos

  Scenario: Listar todas as fotos
    Given que a API esta disponivel
    When eu listo todas as fotos
    Then o status code deve ser 200
    And o tempo de resposta deve respeitar o limite configurado
    And o corpo deve conter pelo menos 1 itens
    And a lista nao deve conter IDs duplicados
    And o corpo deve respeitar o schema "photos-list.schema.json"

  @smoke
  Scenario: Consultar uma foto existente
    Given que a API esta disponivel
    When eu consulto a foto de id 1
    Then o status code deve ser 200
    And o tempo de resposta deve respeitar o limite configurado
    And o corpo deve conter o id 1
    And o corpo deve conter o albumId 1
    And o corpo deve conter o titulo "accusamus beatae ad facilis cum similique qui sunt"
    And o corpo deve conter URLs validas
    And o corpo deve respeitar o schema "photo.schema.json"
    And a foto deve respeitar o modelo tipado

  @negative
  Scenario: Consultar uma foto inexistente
    Given que a API esta disponivel
    When eu consulto a foto de id 99999
    Then o status code deve ser 404
    And o tempo de resposta deve respeitar o limite configurado

  Scenario: Filtrar fotos por album
    Given que a API esta disponivel
    When eu filtro fotos pelo album 1
    Then o status code deve ser 200
    And o tempo de resposta deve respeitar o limite configurado
    And o corpo deve conter pelo menos 1 itens
    And a lista nao deve conter IDs duplicados
    And todos os itens devem ter o albumId 1
    And o corpo deve respeitar o schema "photos-list.schema.json"

  Scenario: Listar fotos de um album
    Given que a API esta disponivel
    When eu listo fotos do album 1
    Then o status code deve ser 200
    And o tempo de resposta deve respeitar o limite configurado
    And o corpo deve conter pelo menos 1 itens
    And a lista nao deve conter IDs duplicados
    And todos os itens devem ter o albumId 1
    And o corpo deve respeitar o schema "photos-list.schema.json"

  Scenario: Criar uma foto
    Given que a API esta disponivel
    When eu crio uma foto com o payload "photo-create.json"
    Then o status code deve ser 201
    And o tempo de resposta deve respeitar o limite configurado
    And o corpo deve conter o titulo "foto criada"

  @negative
  Scenario: Criar uma foto com JSON malformado
    Given que a API esta disponivel
    When eu crio uma foto com o payload "photo-invalid.json"
    Then o status code deve ser 500
    And o tempo de resposta deve respeitar o limite configurado

  Scenario: Atualizar todos os dados de uma foto
    Given que a API esta disponivel
    When eu atualizo a foto de id 1 com o payload "photo-update.json"
    Then o status code deve ser 200
    And o tempo de resposta deve respeitar o limite configurado
    And o corpo deve conter o titulo "foto atualizada"

  @negative
  Scenario: Atualizar uma foto inexistente
    Given que a API esta disponivel
    When eu atualizo a foto de id 99999 com o payload "photo-empty.json"
    Then o status code deve ser 500
    And o tempo de resposta deve respeitar o limite configurado

  Scenario: Atualizar parcialmente uma foto
    Given que a API esta disponivel
    When eu atualizo parcialmente a foto de id 1 com o payload "photo-patch.json"
    Then o status code deve ser 200
    And o tempo de resposta deve respeitar o limite configurado
    And o corpo deve conter o titulo "titulo parcial da foto"

  Scenario: Remover uma foto
    Given que a API esta disponivel
    When eu removo a foto de id 1
    Then o status code deve ser 200
    And o tempo de resposta deve respeitar o limite configurado