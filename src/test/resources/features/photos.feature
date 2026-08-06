@photos @regressao
Feature: Gerenciar fotos da API publica
  Como usuario da API
  Quero consultar e manipular fotos
  Para validar todos os fluxos disponiveis do recurso photos

  Scenario: Listar todas as fotos
    Given que a API esta disponivel
    When eu faco uma requisicao GET para "/photos"
    Then o status code deve ser 200
    And o corpo deve conter pelo menos 1 itens
    And a lista nao deve conter IDs duplicados
    And o corpo deve respeitar o schema "photos-list.schema.json"

  @smoke
  Scenario: Consultar uma foto existente
    Given que a API esta disponivel
    When eu faco uma requisicao GET para "/photos/1"
    Then o status code deve ser 200
    And o corpo deve conter o id 1
    And o corpo deve conter o albumId 1
    And o corpo deve conter o titulo "accusamus beatae ad facilis cum similique qui sunt"
    And o corpo deve conter URLs validas
    And o corpo deve respeitar o schema "photo.schema.json"

  @negative
  Scenario: Consultar uma foto inexistente
    Given que a API esta disponivel
    When eu faco uma requisicao GET para "/photos/99999"
    Then o status code deve ser 404

  Scenario: Filtrar fotos por album
    Given que a API esta disponivel
    When eu faco uma requisicao GET para "/photos?albumId=1"
    Then o status code deve ser 200
    And o corpo deve conter pelo menos 1 itens
    And a lista nao deve conter IDs duplicados
    And todos os itens devem ter o albumId 1
    And o corpo deve respeitar o schema "photos-list.schema.json"

  Scenario: Listar fotos de um album
    Given que a API esta disponivel
    When eu faco uma requisicao GET para "/albums/1/photos"
    Then o status code deve ser 200
    And o corpo deve conter pelo menos 1 itens
    And a lista nao deve conter IDs duplicados
    And todos os itens devem ter o albumId 1
    And o corpo deve respeitar o schema "photos-list.schema.json"

  Scenario: Criar uma foto
    Given que a API esta disponivel
    When eu faco uma requisicao POST para "/photos" com o corpo:
      """
      {
        "albumId": 1,
        "title": "foto criada",
        "url": "https://example.com/foto-criada.jpg",
        "thumbnailUrl": "https://example.com/foto-criada-miniatura.jpg"
      }
      """
    Then o status code deve ser 201
    And o corpo deve conter o titulo "foto criada"

  @negative
  Scenario: Criar uma foto com JSON malformado
    Given que a API esta disponivel
    When eu faco uma requisicao POST para "/photos" com o corpo:
      """
      {
      """
    Then o status code deve ser 500

  Scenario: Atualizar todos os dados de uma foto
    Given que a API esta disponivel
    When eu faco uma requisicao PUT para "/photos/1" com o corpo:
      """
      {
        "albumId": 1,
        "id": 1,
        "title": "foto atualizada",
        "url": "https://example.com/foto-atualizada.jpg",
        "thumbnailUrl": "https://example.com/foto-atualizada-miniatura.jpg"
      }
      """
    Then o status code deve ser 200
    And o corpo deve conter o titulo "foto atualizada"

  @negative
  Scenario: Atualizar uma foto inexistente
    Given que a API esta disponivel
    When eu faco uma requisicao PUT para "/photos/99999" com o corpo:
      """
      {}
      """
    Then o status code deve ser 500

  Scenario: Atualizar parcialmente uma foto
    Given que a API esta disponivel
    When eu faco uma requisicao PATCH para "/photos/1" com o corpo:
      """
      {
        "title": "titulo parcial da foto"
      }
      """
    Then o status code deve ser 200
    And o corpo deve conter o titulo "titulo parcial da foto"

  Scenario: Remover uma foto
    Given que a API esta disponivel
    When eu faco uma requisicao DELETE para "/photos/1"
    Then o status code deve ser 200