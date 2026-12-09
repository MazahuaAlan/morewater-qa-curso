package dev.morewater.qalab.pages;
import org.openqa.selenium.TimeoutException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class PaginaDeCheckin extends BasePage {

    public PaginaDeCheckin(WebDriver driver) {
        super(driver);
    }
    //Busca la reserva escribiendo los datos y hace click en buscar. Regresa this porque seguimos en la misma pagina
    public PaginaDeCheckin buscar(String codigo, String apellidos) {
        type("air-checkin-code", codigo);
        type("air-checkin-last", apellidos);
        click("air-checkin-find");
        return this;
    }
    //Nos dice si aparecio el pase con un verdadero o falso 
    public boolean aparecioElPase() {
        try {
            visible("air-checkin-result");
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
    //Leer el estado del Checkin.
    public String estado(){return text("air-checkin-status"); }
    //Hacer click en el boton para hacer checkin.
    public PaginaDeCheckin hacerCheckin() {
        click("air-checkin-do");
        return this;
    }

    }