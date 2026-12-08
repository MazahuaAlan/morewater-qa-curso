package dev.morewater.qalab.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class PaginaDeCitasCare extends BasePage {

    public PaginaDeCitasCare(WebDriver navegador) {
        super(navegador);
    }

    public PaginaDeCitasCare abrir() {
        go("/care/appointments/");
        visible("care-filter");
        return this;
    }

    public PaginaDeCitasCare filtrarPorEstado(String estado) {
        new Select(visible("care-filter")).selectByVisibleText(estado);
        return this;
    }

    public boolean sinCitas() {
        return present("care-no-appts");
    }

    public void irAAgendar() {
        click("care-appts-book");
    }
}