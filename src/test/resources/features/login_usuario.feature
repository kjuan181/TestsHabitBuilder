Feature: Autenticación - Login de usuario

  Scenario: Acceso exitoso al dashboard
    Given El usuario está en la página de login de HabitBuilder
    When Ingresa el email "kjuan181@gmail.com" y la contraseña "123456" y pulsa Iniciar Sesión
    Then Ve el dashboard con el título "HabitBuilder"
