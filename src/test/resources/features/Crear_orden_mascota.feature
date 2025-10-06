Feature: Creación de Orden en Petstore
  @crearordenmascota
  Scenario: Crear una orden de mascota

    When creo el orden de mascota petId 1, quantity 20, shipDate "2025-10-05"
    Then el código de respuesta es 200
    And el type es "placed"