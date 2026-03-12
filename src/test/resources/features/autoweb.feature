Feature: Automatizacion WEB

  # ===== ACCESO A LA PLATAFORMA =====

  @RegistroExitoso
  Scenario Outline: Registro Exitoso
    Given el usuario ingresa a la pagina
    And valido que la pagina se haya cargado correctamente
    And usuario ingresa a opcion del navbar "sign_up"
    And usuario ingresa su "<usuario>" y "<contrasena>"
    When el usuario da click en el boton de "sign_up"
    Then valido la respuesta del alert "successful"
        #Es el mensaje que se muestra al usuario cuando se registra exitosamente

    Examples:
      | usuario  | contrasena |
      | Branco4    | 123456   |


  @RegistroError
    Scenario Outline: Registro Erroneo
      Given el usuario ingresa a la pagina
      And valido que la pagina se haya cargado correctamente
      And usuario ingresa a opcion del navbar "sign_up"
      And usuario ingresa su "<usuario>" y "<contrasena>"
      When el usuario da click en el boton de "sign_up"
      Then valido la respuesta del alert "exist"
          #Es el mensaje que se muestra al usuario cuando se registra erroneamente

      Examples:
        | usuario  | contrasena |
        | Branco3    | 123456   |


    @LoginExitoso
      Scenario Outline: Login Exitoso
        Given el usuario ingresa a la pagina
        And valido que la pagina se haya cargado correctamente
        And usuario ingresa a opcion del navbar "log_in"
        And usuario ingresa su "<usuario>" y "<contrasena>"
        When el usuario da click en el boton de "log_in"
        Then valido el login correcto

        Examples:
          | usuario  | contrasena |
          | Branco3    | 123456   |


    @CompraConCarrito
      Scenario Outline: Usuario Añade Producto Al Carrito
        Given el usuario ingresa a la pagina
        And valido que la pagina se haya cargado correctamente
        #Login
        And usuario ingresa a opcion del navbar "log_in"
        And usuario ingresa su "<usuario>" y "<contrasena>"
        When el usuario da click en el boton de "log_in"
        Then valido el login correcto
        #Elige Productos
        And el usuario elige la categoria "<categoria>" y el producto "<producto>"
        And el usuario da click en el boton de "add_to_cart"
        Then valido la respuesta del alert "added"
        And usuario regresa a la pagina principal
        And el usuario elige la categoria "<categoria2>" y el producto "<producto2>"
        And el usuario da click en el boton de "add_to_cart"
        Then valido la respuesta del alert "added"
        And usuario regresa a la pagina principal
        And el usuario elige la categoria "<categoria3>" y el producto "<producto3>"
        And el usuario da click en el boton de "add_to_cart"
        Then valido la respuesta del alert "added"
        And usuario regresa a la pagina principal
        #Carrito
        And el usuario da click en el boton de "cart"
        Then los siguientes productos deberian estar en el carrito:
              | <producto>    |
              | <producto2>     |
              | <producto3>        |
        And el usuario da click en el boton de "place_order"
        And ingresa su "<nombre>" "<pais>" "<ciudad>" "<tarjeta>" "<mes>" "<año>"
        When el usuario da click en el boton de "purchase"
        Then valido el modal compra exitosa
        Examples:
          | usuario  | contrasena |categoria  | producto          |categoria2 | producto2         |categoria3  | producto3          | nombre | pais      | ciudad    | tarjeta   | mes  | año  |
          | Branco3    | 123456   | phones    | Sony xperia z5    |Laptops    |MacBook air      | Monitors| Apple monitor 24 | Branco | Peru    | Chiclayo | 1234567890123456 | Marzo   | 2026 |








