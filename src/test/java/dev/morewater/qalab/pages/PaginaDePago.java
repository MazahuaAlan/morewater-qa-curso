package dev.morewater.qalab.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PaginaDePago extends BasePage {

    public PaginaDePago(WebDriver driver) {
        super(driver);
    }
    public PaginaDePago abrir() {
        click("air-method-wallet");
        return this;
    }
    public PaginaDePago elegirTarjeta(){
        click("air-method-card");
        return this;
    }
    public long tarifa() {return cents(text("air-sum-fare"));}
    public long iva() {return cents(text("air-sum-iva"));}
    public long asientosEspacio() {return cents(text("air-sum-legroom"));}
    public long asientos() {return cents(text("air-sum-seats"));}
    public long tua() {return cents(text("air-sum-tua"));}
    public long total() {return cents(text("air-sum-total"));}

    public PaginaDeConfirmacion pagar() {
        click("air-pay");
        return new PaginaDeConfirmacion(driver);
    }

}
