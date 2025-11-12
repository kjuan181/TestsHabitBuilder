package interaction;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

public class AbrirPaginaDeRegistro implements Interaction {

    private final String url;

    public AbrirPaginaDeRegistro(String url) {
        this.url = url;
    }

    public static AbrirPaginaDeRegistro en(String url) {
        return Tasks.instrumented(AbrirPaginaDeRegistro.class, url);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url(url));
    }
}