package dev.morewater.qalab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class PaginaCare extends BasePage {

    public PaginaCare(WebDriver navegador) {
        super(navegador);
    }

    // --- TRANSICION ---
    public PaginaCare abrir() {
        go("/care/");
        visible("care-progress-text");
        return this;
    }

    public PaginaCare cambiarRol(String rolVisible){
        visible("care-role");
        Select selector = new Select(driver.findElement(By.cssSelector("[data-test='care-role']")));
        selector.selectByVisibleText(rolVisible);
        return this;
    }

    public PaginaCare abrirVistaDeMedico(){
        go("/care/doctor/");
        visible("care-role");
        return this;
    }

    // --- COMPROBACION Y PREGUNTAS---
    public boolean estaEnPantalla() {
        return present("care-rolebar");
    }

    public String porcentajeDePerfil() {
        return text("care-progress-text");
    }

    public boolean noTieneCitasProximas() {
        return present("care-no-next");
    }

    public String mensajeSinCitas() {
        return text("care-no-next");
    }

    public boolean sePuedeAgendarCita() {
        return present("care-go-book");
    }

    public boolean muestraAccesoProhibido() {
        return present("care-forbidden");
    }
}