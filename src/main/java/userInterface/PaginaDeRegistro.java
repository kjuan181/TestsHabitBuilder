package userInterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaDeRegistro {
    public static final Target BOTON_REGISTRARSE = Target.the("Botón para ir a registro")
            .locatedBy("//button[contains(text(), 'Registrarse')]");

    public static final Target CAMPO_NOMBRE = Target.the("Campo Nombre")
            .located(By.id("registro-nombre"));

    public static final Target CAMPO_EMAIL = Target.the("Campo Email")
            .located(By.id("registro-email"));

    public static final Target CAMPO_PASSWORD = Target.the("Campo Contraseña")
            .located(By.id("registro-password"));

    public static final Target CAMPO_CONFIRMAR_PASSWORD = Target.the("Campo Confirmar Contraseña")
            .located(By.id("registro-confirm-password"));

    public static final Target BOTON_REGISTRAR = Target.the("Botón Crear Cuenta")
            .locatedBy("//button[@type='submit' and contains(text(),'Crear Cuenta')]");

    public static final Target MENSAJE_BIENVENIDA = Target.the("Mensaje de registro exitoso")
            .locatedBy("//div[contains(text(),'¡Registro exitoso!') and contains(@class, 'font-semibold')]");
}
