package task;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.*;

import userInterface.LoginUsuarioPageUI;

public class IniciarSesionConEmailDeRegistroTask implements Task {

    private final String password;

    public IniciarSesionConEmailDeRegistroTask(String password) {
        this.password = password;
    }

    public static Performable conPassword(String password) {
        return Tasks.instrumented(IniciarSesionConEmailDeRegistroTask.class, password);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String email = "emailejemplo@gmail.com"; // email fijo solicitado

        actor.attemptsTo(
                WaitUntil.the(LoginUsuarioPageUI.CAMPO_EMAIL, isVisible()).forNoMoreThan(8).seconds(),
                Enter.theValue(email).into(LoginUsuarioPageUI.CAMPO_EMAIL),
                Enter.theValue(password).into(LoginUsuarioPageUI.CAMPO_PASSWORD),

                WaitUntil.the(LoginUsuarioPageUI.BOTON_INICIAR_SESION, isClickable()).forNoMoreThan(8).seconds(),
                Click.on(LoginUsuarioPageUI.BOTON_INICIAR_SESION)
        );
    }
}
