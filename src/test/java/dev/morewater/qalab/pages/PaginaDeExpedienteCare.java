package dev.morewater.qalab.pages;

import org.openqa.selenium.WebDriver;

public class PaginaDeExpedienteCare extends BasePage {

    public PaginaDeExpedienteCare(WebDriver navegador) {
        super(navegador);
    }

    public PaginaDeExpedienteCare abrir() {
        go("/care/records/");
        return this;
    }

    public boolean sinConsultas() {
        return present("care-no-records");
    }

    public boolean sinDocumentos() {
        return present("care-records-nodocs");
    }

    public void irAPerfil() {
        click("care-records-profile");
    }

    public void irAAgendar() {
        click("care-records-book");
    }
}