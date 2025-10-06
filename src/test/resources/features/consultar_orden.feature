Feature: Consultar orden creada en PetStore
  @consultarordenmascota
  Scenario Outline: Consultar una orden existente por su ID
    Given estoy en la pagina de mascotas
    When hago la consulto de la orden usando el id 12
    Then el código de respuesta debe ser 200

    Examples:
      | IdOrden |
      | 12      |
      | 15      |