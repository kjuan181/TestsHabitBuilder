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

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import task.RegistrarUsuario;            // Tu Task de registro ORIGINAL (nombre,email,password,confirmPassword)
import task.IniciarSesionTask;          // Task de login
import userInterface.PaginaDeRegistro;  // PageUI de registro
import userInterface.LoginUsuarioPageUI;// PageUI de login
import question.LoginExitoso;           // Valida /dashboard o header y ausencia de error
import net.serenitybdd.screenplay.actions.Click;

public class RegistroYLoginStepDefinitions {

    private Actor usuario;
    private WebDriver driver;

    private String emailGenerado;

    @Before
    public void preparar() {
        driver = new ChromeDriver();
        usuario = Actor.named("Usuario").can(BrowseTheWeb.with(driver));
    }

    @Given("El usuario abre la página de autenticación")
    public void abreAutenticacion() {
        usuario.attemptsTo(Open.url("http://localhost:8080/auth"));
    }

    @When("Se registra con nombre {string} y email aleatorio y contraseña {string}")
    public void seRegistra(String nombre, String password) {
        emailGenerado = "qa." + System.currentTimeMillis() + "@mail.test";

        // Si tu UI requiere pulsar "Registrarse" para ver el formulario:
        usuario.attemptsTo(
                WaitUntil.the(PaginaDeRegistro.BOTON_REGISTRARSE, isVisible()).forNoMoreThan(8).seconds(),
                Click.on(PaginaDeRegistro.BOTON_REGISTRARSE)
        );

        usuario.attemptsTo(
                RegistrarUsuario.conDatos(nombre, emailGenerado, password, password)
        );
    }

    @When("Cambia a la pestaña de Iniciar Sesión")
    public void cambiaATabLogin() {
        usuario.attemptsTo(
                WaitUntil.the(LoginUsuarioPageUI.BOTON_INICIAR_SESION_TAB, isVisible()).forNoMoreThan(8).seconds(),
                Click.on(LoginUsuarioPageUI.BOTON_INICIAR_SESION_TAB)
        );
    }

    @When("Inicia sesión con el email registrado y la contraseña {string}")
    public void iniciaSesionRegistrado(String password) {
        usuario.attemptsTo(IniciarSesionTask.con(emailGenerado, password));
    }

    private void cambiarAFocoDeUltimaPestana() {
        var d = BrowseTheWeb.as(usuario).getDriver();
        var handles = d.getWindowHandles();
        String last = handles.stream().reduce((f, s) -> s).orElse(d.getWindowHandle());
        d.switchTo().window(last);
    }

    @Then("Ve el dashboard integrado con el título {string}")
    public void veDashboardIntegrado(String titulo) {
        cambiarAFocoDeUltimaPestana();
        usuario.attemptsTo(
                WaitUntil.the(LoginUsuarioPageUI.HEADER_APP_TITULO,
                        net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible()
                ).forNoMoreThan(12).seconds()
        );
        usuario.should(
                net.serenitybdd.screenplay.GivenWhenThen.seeThat(
                        question.LoginExitoso.esVisibleDashboardSinError(),
                        org.hamcrest.Matchers.equalTo(true)
                )
        );
    }


    @After
    public void cerrar() {
        if (driver != null) driver.quit();
    }
}
