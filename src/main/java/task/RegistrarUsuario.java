package task;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import userInterface.PaginaDeRegistro;

public class RegistrarUsuario implements Task {
    private final String nombre;
    private final String email;
    private final String password;
    private final String confirmPassword;

    public RegistrarUsuario(String nombre, String email, String password, String confirmPassword) {
        this.nombre = nombre;
        this.email = email;
        this.password = password;
        this.confirmPassword = confirmPassword;
    }

    public static Performable conDatos(String nombre, String email, String password, String confirmPassword) {
        return Tasks.instrumented(RegistrarUsuario.class, nombre, email, password, confirmPassword);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(nombre).into(PaginaDeRegistro.CAMPO_NOMBRE),
                Enter.theValue(email).into(PaginaDeRegistro.CAMPO_EMAIL),
                Enter.theValue(password).into(PaginaDeRegistro.CAMPO_PASSWORD),
                Enter.theValue(confirmPassword).into(PaginaDeRegistro.CAMPO_CONFIRMAR_PASSWORD),
                Click.on(PaginaDeRegistro.BOTON_REGISTRAR)
        );
    }
}