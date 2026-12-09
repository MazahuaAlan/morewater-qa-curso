package dev.morewater.qalab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class PaginaDeBanco extends BasePage {
    
    public PaginaDeBanco(WebDriver driver) {
        super(driver);
    }
    
    public PaginaDeBanco abrir() {
        go("/bank/");
        return this;
    }
    
    public boolean estaEnPantalla() {
        return present("bank-account-main");   
    }

    /** Espera a que las cuentas bancarias estén en pantalla antes de dejar seguir al test. */
    public PaginaDeBanco esperarAQueCargue() {
        visible("bank-account-main");
        visible("bank-account-savings");
        return this;
    }

    public long saldoCuentaPrincipal() {
        return cents(text("bank-balance-main"));
    }

    public long saldoCuentaAhorro() {
        return cents(text("bank-balance-savings"));
    }

    public String muestraCuentaCLABE() {
        return text("bank-my-clabe");
    }

    public PaginaDeBanco traspasar(String monto, String opcion) {
        long antes = calls();
        type("bank-move-amount", monto);
        new Select(visible("bank-move-dir")).selectByVisibleText(opcion);
        click("bank-move-submit");
        waitForCallsAfter(antes);
        return this;
    }
    
    public PaginaDeBanco verMovimientos() {
        click("bank-go-movements");
        return this;
    }

    public PaginaDeBanco hacerTransferencia() {
        click("bank-go-transfer");
        return this;
    }

    public boolean muestraUltimosMovimientos() {
        return present("bank-recent");
    }

    public int cantidadUltimosMovimientos() {
        return driver.findElements(
            By.cssSelector("[data-test^='bank-recent-item']")).size();    
    }
}
