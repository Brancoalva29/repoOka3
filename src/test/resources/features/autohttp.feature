@AutoHTTP
Feature: Automatizacion HTTP - Petstore API (Store)

  #----------------------------------------POST----------------------------------------
  @CPPost200
  Scenario: Consulto una orden
      Given que preparo la orden
      """
      {
        "id": 1,
        "petId": 5,
        "quantity": 2,
        "shipDate": "2026-03-11T15:20:35.092Z",
        "status": "placed",
        "complete": true
      }
      """
      When envio la peticion "POST" al endpoint "/store/order"
      Then la respuesta debe tener codigo 200
      And el cuerpo debe contener el status "placed"
      And imprimo el valor de la respuesta del api

  @CPPost400
  Scenario: Consulto una orden por post, quitandole una coma al body para que caiga en error
    Given que preparo la orden
        """
        {
          "id": 1
          "petId": 5,
          "quantity": 2,
          "shipDate": "2026-03-11T15:20:35.092Z",
          "status": "placed"
        }
        """
        When envio la peticion "POST" al endpoint "/store/order"
        Then la respuesta debe tener codigo 400
        And imprimo el valor de la respuesta del api

   #----------------------------------------GET----------------------------------------
   @CPGet200
    Scenario: Consultar una orden
      When envio la peticion "GET" al endpoint "/store/order/2"
      Then la respuesta debe tener codigo 200
      And imprimo el valor de la respuesta del api

  @CPGet400
      Scenario: Consultar una orden
        When envio la peticion "GET" al endpoint "/store/order/a"
        Then la respuesta debe tener codigo 404
        And imprimo el valor de la respuesta del api

  #----------------------------------------PUT----------------------------------------
  @CPPut200
    Scenario: Actualizar una orden
      Given que preparo la orden
      """
      {
        "id": 0,
        "category": {
          "id": 0,
          "name": "string"
        },
        "name": "doggie",
        "photoUrls": [
          "string"
        ],
        "tags": [
          {
            "id": 0,
            "name": "string"
          }
        ],
        "status": "available"
      }
      """
      When envio la peticion "PUT" al endpoint "/pet"
      Then la respuesta debe tener codigo 200
      And imprimo el valor de la respuesta del api

  #----------------------------------------DELETE----------------------------------------
  @CPDelete404
    Scenario: Eliminar una orden
      When envio la peticion "DELETE" al endpoint "/store/order/1"
      Then la respuesta debe tener codigo 404





