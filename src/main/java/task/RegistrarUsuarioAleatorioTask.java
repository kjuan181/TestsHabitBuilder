package task;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import userInterface.PaginaDeRegistro;

public class RegistrarUsuarioAleatorioTask implements Task {

    private final String nombre;
    private final String password;

    public RegistrarUsuarioAleatorioTask(String nombre, String password) {
        this.nombre = nombre;
        this.password = password;
    }

    public static Performable con(String nombre, String password) {
        return Tasks.instrumented(RegistrarUsuarioAleatorioTask.class, nombre, password);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String email = "emailejemplo@gmail.com"; // email fijo solicitado

        actor.attemptsTo(
                WaitUntil.the(PaginaDeRegistro.BOTON_REGISTRARSE, isVisible()).forNoMoreThan(8).seconds(),
                net.serenitybdd.screenplay.actions.Click.on(PaginaDeRegistro.BOTON_REGISTRARSE),

                WaitUntil.the(PaginaDeRegistro.CAMPO_NOMBRE, isVisible()).forNoMoreThan(8).seconds(),
                Enter.theValue(nombre).into(PaginaDeRegistro.CAMPO_NOMBRE),
                Enter.theValue(email).into(PaginaDeRegistro.CAMPO_EMAIL),
                Enter.theValue(password).into(PaginaDeRegistro.CAMPO_PASSWORD),
                Enter.theValue(password).into(PaginaDeRegistro.CAMPO_CONFIRMAR_PASSWORD),
                Click.on(PaginaDeRegistro.BOTON_REGISTRAR)
        );
    }
}
