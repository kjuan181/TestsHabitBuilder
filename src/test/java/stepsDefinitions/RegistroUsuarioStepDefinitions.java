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
import task.RegistrarUsuario;
import userInterface.PaginaDeRegistro;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.questions.Text;
import static org.hamcrest.Matchers.containsString;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

public class RegistroUsuarioStepDefinitions {
    private Actor usuario;
    private WebDriver driver;

    @Before
    public void prepararEscenario() {
        driver = new ChromeDriver();
        usuario = Actor.named("Usuario").can(BrowseTheWeb.with(driver));
    }

    @Given("El usuario está en la página de registro de HabitBuilder")
    public void usuarioEnPaginaRegistro() {
        usuario.attemptsTo(
                Open.url("http://localhost:8081/auth"),
                net.serenitybdd.screenplay.actions.Click.on(PaginaDeRegistro.BOTON_REGISTRARSE)
        );
    }

    @When("Ingresa el nombre {string}, el correo {string}, la contraseña {string} y la confirmación {string}")
    public void ingresaDatosRegistro(String nombre, String correo, String clave, String confirmarClave) {
        usuario.attemptsTo(
                RegistrarUsuario.conDatos(nombre, correo, clave, confirmarClave)
        );
    }

    @Then("Ve el mensaje de bienvenida {string}")
    public void validaMensajeBienvenida(String mensajeEsperado) {
        usuario.should(
                seeThat(
                        Text.of(PaginaDeRegistro.MENSAJE_BIENVENIDA), containsString(mensajeEsperado)
                )
        );
    }

    @After
    public void cerrarNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }
}
