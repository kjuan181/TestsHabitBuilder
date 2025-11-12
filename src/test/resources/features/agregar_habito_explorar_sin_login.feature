Feature: Agregar hábito reutilizando sesión

  Scenario: Agregar "Beber 8 vasos de agua" sin volver a loguear
    Given Sesión iniciada sin login
    When Agrega desde Explorar el hábito "Beber 8 vasos de agua"
    Then El hábito agregado "Beber 8 vasos de agua" aparece en Mis Hábitos
