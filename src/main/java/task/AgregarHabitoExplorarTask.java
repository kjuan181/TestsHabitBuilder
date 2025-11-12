package task;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.*;

import userInterface.ExplorarHabitosUI;

public class AgregarHabitoExplorarTask implements Task {

    public static Performable beberOchoVasosDeAgua() {
        return Tasks.instrumented(AgregarHabitoExplorarTask.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ExplorarHabitosUI.TAB_EXPLORAR, isVisible()).forNoMoreThan(8).seconds(),
                Click.on(ExplorarHabitosUI.TAB_EXPLORAR),

                WaitUntil.the(ExplorarHabitosUI.HABITO_AGUA_TITULO, isVisible()).forNoMoreThan(8).seconds(),
                WaitUntil.the(ExplorarHabitosUI.HABITO_AGUA_BOTON_AGREGAR, isClickable()).forNoMoreThan(8).seconds(),
                Click.on(ExplorarHabitosUI.HABITO_AGUA_BOTON_AGREGAR)
        );
    }
}
