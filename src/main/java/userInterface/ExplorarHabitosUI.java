package userInterface;

import net.serenitybdd.screenplay.targets.Target;

public class ExplorarHabitosUI {

    public static final Target TAB_EXPLORAR = Target.the("Pestaña Explorar")
            .locatedBy("//button[@role='tab' and normalize-space(.)='Explorar']");

    public static final Target TAB_MIS_HABITOS = Target.the("Pestaña Mis Hábitos")
            .locatedBy("//button[@role='tab' and normalize-space(.)='Mis Hábitos']");

    public static final Target HABITO_AGUA_TITULO = Target.the("Hábito 'Beber 8 vasos de agua'")
            .locatedBy("//h3[contains(@class,'font-semibold') and normalize-space(.)='Beber 8 vasos de agua']");

    public static final Target HABITO_AGUA_BOTON_AGREGAR = Target.the("Botón Agregar del hábito 'Beber 8 vasos de agua'")
            .locatedBy("//h3[normalize-space(.)='Beber 8 vasos de agua']/ancestor::div[contains(@class,'flex')][1]//button[contains(normalize-space(.),'Agregar')]");
}
