package stepsDefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver; // <-- usar ChromeDriver directo

import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

import task.RegistrarUsuario;               // (nombre, email, password, confirmPassword)
import task.IniciarSesionTask;             // login
import task.AgregarHabitoExplorarTask;     // agregar hábito desde Explorar
import userInterface.PaginaDeRegistro;     // PageUI registro
import userInterface.LoginUsuarioPageUI;   // PageUI login
import userInterface.ExplorarHabitosUI;    // PageUI explorar/mis hábitos
import question.LoginExitoso;              // éxito real de login

import java.util.Set;
import java.util.stream.Collectors;

public class RegistroLoginAgregarHabitoStepDefinitions {

    private Actor usuario;
    private WebDriver driver;

    // Sesión compartida para reutilizar en otros escenarios si lo deseas
    private static Set<Cookie> COOKIES_GUARDADAS = null;
    private static String AUTH_TOKEN_GUARDADO = null;
    private static final String AUTH_LS_KEY = "auth_token";

    private String emailGenerado;
    private final String password = "123456";

    @Before
    public void preparar() {
        // Si necesitas setear el path del driver manualmente:
        // System.setProperty("webdriver.chrome.driver", "C:\\ruta\\a\\chromedriver.exe");
        driver = new ChromeDriver();
        usuario = Actor.named("Usuario").can(BrowseTheWeb.with(driver));
    }

    private void cambiarAFocoDeUltimaPestana() {
        var d = driver;
        var handles = d.getWindowHandles();
        String last = handles.stream().reduce((f, s) -> s).orElse(d.getWindowHandle());
        d.switchTo().window(last);
    }

    @Given("El usuario se registra e inicia sesión en HabitBuilder")
    public void registrarEIniciarSesion() {
        usuario.attemptsTo(Open.url("http://localhost:8080/auth"));

        usuario.attemptsTo(
                WaitUntil.the(PaginaDeRegistro.BOTON_REGISTRARSE, isVisible()).forNoMoreThan(8).seconds(),
                Click.on(PaginaDeRegistro.BOTON_REGISTRARSE)
        );

        emailGenerado = "qa." + System.currentTimeMillis() + "@mail.test";

        usuario.attemptsTo(
                RegistrarUsuario.conDatos("Camilo QA", emailGenerado, password, password)
        );

        usuario.attemptsTo(
                WaitUntil.the(LoginUsuarioPageUI.BOTON_INICIAR_SESION_TAB, isVisible()).forNoMoreThan(8).seconds(),
                Click.on(LoginUsuarioPageUI.BOTON_INICIAR_SESION_TAB)
        );

        usuario.attemptsTo(
                IniciarSesionTask.con(emailGenerado, password)
        );

        cambiarAFocoDeUltimaPestana();

        usuario.attemptsTo(
                WaitUntil.the(LoginUsuarioPageUI.HEADER_APP_TITULO, isVisible()).forNoMoreThan(12).seconds()
        );
        usuario.should(seeThat(LoginExitoso.esVisibleDashboardSinError(), equalTo(true)));

        guardarSesionActual();
    }

    @When("Agrega desde Explorar el hábito {string}")
    public void agregaDesdeExplorar(String nombreHabito) {
        usuario.attemptsTo(AgregarHabitoExplorarTask.beberOchoVasosDeAgua());
    }

    @Then("El hábito agregado {string} aparece en Mis Hábitos")
    public void habitoApareceEnMisHabitos(String nombreHabito) {
        usuario.attemptsTo(
                WaitUntil.the(ExplorarHabitosUI.TAB_MIS_HABITOS, isVisible()).forNoMoreThan(8).seconds(),
                Click.on(ExplorarHabitosUI.TAB_MIS_HABITOS),
                WaitUntil.the(ExplorarHabitosUI.HABITO_AGUA_TITULO, isVisible()).forNoMoreThan(12).seconds()
        );
    }

    private void guardarSesionActual() {
        COOKIES_GUARDADAS = driver.manage().getCookies().stream().collect(Collectors.toSet());
        try {
            AUTH_TOKEN_GUARDADO = (String) ((JavascriptExecutor) driver)
                    .executeScript("return window.localStorage.getItem(arguments[0]);", AUTH_LS_KEY);
        } catch (Exception ignored) {}
    }

    public void restaurarSesionYEntrarAlDashboard() {
        if (COOKIES_GUARDADAS == null && AUTH_TOKEN_GUARDADO == null) return;
        driver.get("http://localhost:8080/");
        if (COOKIES_GUARDADAS != null) {
            for (Cookie c : COOKIES_GUARDADAS) {
                try { driver.manage().addCookie(c); } catch (Exception ignored) {}
            }
        }
        if (AUTH_TOKEN_GUARDADO != null) {
            try {
                ((JavascriptExecutor) driver)
                        .executeScript("window.localStorage.setItem(arguments[0], arguments[1]);",
                                AUTH_LS_KEY, AUTH_TOKEN_GUARDADO);
            } catch (Exception ignored) {}
        }
        driver.navigate().to("http://localhost:8080/dashboard");
    }

    @After
    public void cerrar() {
        if (driver != null) driver.quit();
    }
}
