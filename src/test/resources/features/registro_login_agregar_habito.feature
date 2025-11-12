Feature: Registro, Login y agregar hábito desde Explorar

  Scenario: Registrar, iniciar sesión y agregar "Beber 8 vasos de agua" a Mis Hábitos
    Given El usuario se registra e inicia sesión en HabitBuilder
    When Agrega desde Explorar el hábito "Beber 8 vasos de agua"
    Then El hábito agregado "Beber 8 vasos de agua" aparece en Mis Hábitos
