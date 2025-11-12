Feature: Registro y Login integrados

  Scenario: Usuario se registra y accede al dashboard
    Given El usuario abre la página de autenticación
    When Se registra con nombre "Camilo QA" y email aleatorio y contraseña "123456"
    And Cambia a la pestaña de Iniciar Sesión
    And Inicia sesión con el email registrado y la contraseña "123456"
    Then Ve el dashboard integrado con el título "HabitBuilder"
