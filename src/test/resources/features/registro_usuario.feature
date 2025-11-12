Feature: Registro de usuario en HabitBuilder

  Scenario: Registro exitoso de un usuario
    Given El usuario está en la página de registro de HabitBuilder
    When Ingresa el nombre "Juan Pérez", el correo "prueba@email.com", la contraseña "ClaveSegura123!" y la confirmación "ClaveSegura123!"
    Then Ve el mensaje de bienvenida ""
