package userInterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginUsuarioPageUI {

    public static final Target BOTON_INICIAR_SESION_TAB = Target.the("Pestaña 'Iniciar Sesión'")
            .locatedBy("//button[contains(normalize-space(.), 'Iniciar Sesión')]");

    public static final Target CAMPO_EMAIL = Target.the("Campo Email de Login")
            .locatedBy("#login-email, input[name='email']");

    public static final Target CAMPO_PASSWORD = Target.the("Campo Contraseña de Login")
            .locatedBy("#login-password, input[name='password']");

    public static final Target BOTON_INICIAR_SESION = Target.the("Botón Iniciar Sesión")
            .located(By.cssSelector("button[type='submit']"));
    // Si no funciona, usa:
    // .locatedBy("//button[contains(normalize-space(.),'Iniciar Sesión')]");

    public static final Target MENSAJE_ERROR = Target.the("Toast de error de login")
            .locatedBy("//li[@role='status' and contains(@class,'destructive')]");

    public static final Target HEADER_APP_TITULO = Target.the("Header con título de la app")
            .locatedBy("//header//h1[contains(.,'HabitBuilder')]");
}
