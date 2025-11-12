Feature: Añadir hábito desde Explorar

  Scenario: Agregar "Beber 8 vasos de agua" a Mis Hábitos
    Given El usuario ha iniciado sesión en HabitBuilder
    When Agrega el hábito sugerido "Beber 8 vasos de agua" desde Explorar
    Then El hábito "Beber 8 vasos de agua" aparece en Mis Hábitos
