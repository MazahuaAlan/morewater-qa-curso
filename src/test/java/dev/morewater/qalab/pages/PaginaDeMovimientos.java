package dev.morewater.qalab.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;


public class PaginaDeMovimientos extends BasePage {

    public PaginaDeMovimientos(WebDriver driver) {
        super(driver);
    }

    public PaginaDeMovimientos abrir() {
        go("/bank/movements/");
        return this;
    }

    public PaginaDeMovimientos esperarAQueCargue() {
        visible("bank-table");
        return this;
    }

    public boolean estaEnPantalla() {
        return present("bank-serch");
    }
    
    public PaginaDeMovimientos buscar(String texto) {
        type("bank-search", texto);
        return this;
    }

    public boolean muestraConcepto(String id) {
        return present("bank-concept-" + id);
    }

    public String obtenerConcepto(String id) {
        return text("bank-concept-" + id);
    }

    public int cantidadMovimientos() {
        return driver.findElements(
            By.cssSelector("[data-test^='bank-row-']")).size();    
    }

    public int cantidadPaginas() {
        return driver.findElements(
            By.xpath("//*[starts-with(@data-test, 'bank-page-') and substring(@data-test, string-length(@data-test)) >= '0' and substring(@data-test, string-length(@data-test)) <= '9']")
        ).size();
    }

    public PaginaDeMovimientos siguientePagina() {
        //click("bank-page-next");
        WebElement boton = visible("bank-page-next");

        new Actions(driver)
            .moveToElement(boton)
            .click()
            .perform();
        return this;
    }

    public boolean puedeAvanzarPagina() {
        return visible("bank-page-next").isEnabled();
    }


    //Ordenar por cargo
    public PaginaDeMovimientos ordenarPorCargo() {
        click("bank-sort-amount");
        return this;
    }

    public String obtenerCargo(String id) {
        return text("bank-debit-" + id);
    }

    public String obtenerAbono(String id) {
        return text("bank-credit-" + id);
    }
    

    
    
}
