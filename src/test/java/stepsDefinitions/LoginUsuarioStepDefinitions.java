package stepsDefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.Matchers.equalTo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import task.IniciarSesionTask;
import userInterface.LoginUsuarioPageUI;
import question.LoginExitoso;

public class LoginUsuarioStepDefinitions {

    private Actor usuario;
    private WebDriver driver;

    @Before
    public void prepararEscenario() {
        driver = new ChromeDriver();
        usuario = Actor.named("Usuario").can(BrowseTheWeb.with(driver));
    }

    @Given("El usuario está en la página de login de HabitBuilder")
    public void usuarioEnPaginaLogin() {
        usuario.attemptsTo(
                Open.url("http://localhost:8080/auth")
                // Si /auth abre en Registro, descomenta:
                // , net.serenitybdd.screenplay.actions.Click.on(LoginUsuarioPageUI.BOTON_INICIAR_SESION_TAB)
        );
    }

    @When("Ingresa el email {string} y la contraseña {string} y pulsa Iniciar Sesión")
    public void ingresaCredenciales(String email, String password) {
        usuario.attemptsTo(
                IniciarSesionTask.con(email, password)
        );
    }

    private void cambiarAFocoDeUltimaPestana() {
        var d = BrowseTheWeb.as(usuario).getDriver();
        java.util.Set<String> handles = d.getWindowHandles();
        String last = handles.stream().reduce((f, s) -> s).orElse(d.getWindowHandle());
        d.switchTo().window(last);
    }

    @Then("Ve el dashboard con el título {string}")
    public void validaDashboard(String tituloEsperado) {
        // Si la autenticación abre una nueva pestaña, cambia el foco
        cambiarAFocoDeUltimaPestana();

        // Espera a ver el header del dashboard
        usuario.attemptsTo(
                WaitUntil.the(LoginUsuarioPageUI.HEADER_APP_TITULO, isVisible()).forNoMoreThan(10).seconds()
        );

        // Verifica éxito real (URL /dashboard o header visible y sin error)
        usuario.should(seeThat(LoginExitoso.esVisibleDashboardSinError(), equalTo(true)));
    }

    @After
    public void cerrarNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }
}
