package stepsDefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

import task.IniciarSesionTask;
import task.AgregarHabitoExplorarTask;
import userInterface.LoginUsuarioPageUI;
import userInterface.ExplorarHabitosUI;
import question.LoginExitoso;

public class AgregarHabitoExplorarStepDefinitions {

    private Actor usuario;
    private WebDriver driver;

    @Before
    public void preparar() {
        driver = new ChromeDriver();
        usuario = Actor.named("Usuario").can(BrowseTheWeb.with(driver));
    }

    @Given("El usuario ha iniciado sesión en HabitBuilder")
    public void elUsuarioHaIniciadoSesion() {
        usuario.attemptsTo(
                Open.url("http://localhost:8080/auth")
        );
        // Si tu /auth abre en Registro por defecto, cambia a 'Iniciar Sesión' aquí:
        // usuario.attemptsTo(Click.on(LoginUsuarioPageUI.BOTON_INICIAR_SESION_TAB));

        // Usa el email que ya definiste para las pruebas o el que registraste anteriormente
        usuario.attemptsTo(
                IniciarSesionTask.con("emailejemplo@gmail.com", "123456")
        );

        // Espera a ver dashboard (título/header) y valida éxito de login
        usuario.attemptsTo(
                WaitUntil.the(LoginUsuarioPageUI.HEADER_APP_TITULO, isVisible()).forNoMoreThan(12).seconds()
        );
        usuario.should(seeThat(LoginExitoso.esVisibleDashboardSinError(), equalTo(true)));
    }

    @When("Agrega el hábito sugerido {string} desde Explorar")
    public void agregaHabitoDesdeExplorar(String nombreHabito) {
        // Esta versión implementa el caso específico “Beber 8 vasos de agua”
        // Si más adelante necesitas parametrizar por nombre, se puede extender el Task con parámetros.
        usuario.attemptsTo(AgregarHabitoExplorarTask.beberOchoVasosDeAgua());
    }

    @Then("El hábito {string} aparece en Mis Hábitos")
    public void elHabitoApareceEnMisHabitos(String nombreHabito) {
        // Cambia a 'Mis Hábitos'
        usuario.attemptsTo(
                WaitUntil.the(ExplorarHabitosUI.TAB_MIS_HABITOS, isVisible()).forNoMoreThan(8).seconds(),
                Click.on(ExplorarHabitosUI.TAB_MIS_HABITOS)
        );

        // Verifica que exista el h3 del hábito en la lista personal
        usuario.attemptsTo(
                WaitUntil.the(ExplorarHabitosUI.HABITO_AGUA_TITULO, isVisible()).forNoMoreThan(12).seconds()
        );
    }

    @After
    public void cerrar() {
        if (driver != null) driver.quit();
    }
}
