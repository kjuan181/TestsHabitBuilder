package question;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import userInterface.LoginUsuarioPageUI;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

public class LoginExitoso implements Question<Boolean> {

    public static LoginExitoso esVisibleDashboardSinError() { return new LoginExitoso(); }

    @Override
    public Boolean answeredBy(Actor actor) {
        boolean urlDashboard = false;
        boolean headerVisible = false;
        boolean hayError = false;

        try {
            String currentUrl = BrowseTheWeb.as(actor).getDriver().getCurrentUrl();
            urlDashboard = currentUrl != null && currentUrl.contains("/dashboard");
        } catch (Exception ignored) {}

        try { headerVisible = LoginUsuarioPageUI.HEADER_APP_TITULO.resolveFor(actor).isVisible(); } catch (Exception ignored) {}
        try { hayError = !LoginUsuarioPageUI.MENSAJE_ERROR.resolveAllFor(actor).isEmpty(); } catch (Exception ignored) {}

        return (urlDashboard || headerVisible) && !hayError;
    }
}
