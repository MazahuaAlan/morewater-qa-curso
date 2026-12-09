package dev.morewater.qalab.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class PaginaDeCare extends BasePage {

    public PaginaDeCare(WebDriver navegador) {
        super(navegador);
    }

    public PaginaDeCare abrir() {
        go("/care/");
        visible("care-profile-card");
        return this;
    }

    public boolean estaEnPantalla() {
        return present("care-profile-card");
    }

    /** "0 %" -> 0 */
    public int porcentajeDelPerfil() {
        return Integer.parseInt(text("care-progress-text").replaceAll("[^0-9]", ""));
    }

    public boolean noHayCitasProximas() {
        return present("care-no-next");
    }

    /** Solo lee la opcion seleccionada, no la cambia. */
    public String rolActual() {
        return new Select(visible("care-role")).getFirstSelectedOption().getText().trim();
    }
}