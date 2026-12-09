package dev.morewater.qalab.pages;

import org.openqa.selenium.WebDriver;

public class PaginaDeComprobante extends BasePage {
     
    public PaginaDeComprobante(WebDriver driver) {
        super(driver);
    }
    
    public PaginaDeComprobante abrir() {
        go("/bank/receipt/?folio=");
        return this;
    }
    
    public boolean estaEnPantalla() {
        return present("bank-receipt-title");   
    }

    /** Espera a que las cuentas bancarias estén en pantalla antes de dejar seguir al test. */
    public PaginaDeComprobante esperarAQueCargue() {
        visible("bank-receipt-folio");
        return this;
    }

    public String transferenciaExitosa() {
        return text("bank-receipt-title");
    }

    public boolean muestraFolioTransferencia() {
        return present("bank-receipt-folio");
    }

    public String obtenerMonto() {
        return text("bank-receipt-amount");
    }

    public String obtenerComision() {
        return text("bank-receipt-fee");
    }

    public PaginaDeComprobante volverAlResumen() {
        click("bank-receipt-home");
        return this;
    }

    public PaginaDeComprobante verMovimientos() {
        click("bank-receipt-movements");
        return this;
    }


}
