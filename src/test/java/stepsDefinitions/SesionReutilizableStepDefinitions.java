package stepsDefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import net.serenitybdd.screenplay.actions.Open;

import java.util.Set;
import java.util.stream.Collectors;

public class SesionReutilizableStepDefinitions {

    private Actor usuario;
    private WebDriver driver;

    // Estado de sesión compartido a nivel de JVM para toda la suite
    private static Set<Cookie> COOKIES_GUARDADAS = null;
    private static String AUTH_TOKEN_GUARDADO = null;

    // Cambia esta clave si tu app guarda el token con otra key
    private static final String AUTH_LS_KEY = "auth_token";

    @Before
    public void preparar() {
        // System.setProperty("webdriver.chrome.driver", "C:\\ruta\\chromedriver.exe");
        driver = new ChromeDriver();
        usuario = Actor.named("Usuario").can(BrowseTheWeb.with(driver));
    }

    @Given("Sesión iniciada sin login")
    public void sesionIniciadaSinLogin() {
        // Si ya hay sesión guardada, restaura e ingresa directo
        if (COOKIES_GUARDADAS != null || AUTH_TOKEN_GUARDADO != null) {
            restaurarSesionYEntrarAlDashboard();
            return;
        }

        // Si no hay sesión guardada, haz login 1 vez y guarda la sesión
        usuario.attemptsTo(Open.url("http://localhost:8080/auth"));

        // Aquí puedes llamar un Step o Task que haga login rápido (por ejemplo IniciarSesionTask)
        // o, si prefieres, realizar los pasos manualmente.
        // Ejemplo con Task existente:
        task.IniciarSesionTask login = new task.IniciarSesionTask("emailejemplo@gmail.com", "123456");
        usuario.attemptsTo(login);

        // Guarda sesión
        guardarSesionActual();

        // Navega al dashboard para dejar al usuario listo
        driver.navigate().to("http://localhost:8080/dashboard");
    }

    private void guardarSesionActual() {
        COOKIES_GUARDADAS = driver.manage().getCookies().stream().collect(Collectors.toSet());
        try {
            AUTH_TOKEN_GUARDADO = (String) ((JavascriptExecutor) driver)
                    .executeScript("return window.localStorage.getItem(arguments[0]);", AUTH_LS_KEY);
        } catch (Exception ignored) {}
    }

    private void restaurarSesionYEntrarAlDashboard() {
        // Visitar el dominio para poder inyectar cookies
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
        // Ir al dashboard autenticado
        driver.navigate().to("http://localhost:8080/dashboard");
    }

    @After
    public void cerrar() {
        if (driver != null) driver.quit();
    }
}
