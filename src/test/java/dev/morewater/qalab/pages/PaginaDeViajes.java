package dev.morewater.qalab.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PaginaDeViajes extends BasePage {

    public PaginaDeViajes(WebDriver driver) {
        super(driver);
    }
    public PaginaDePago elegirBilletera() {
        click("air-method-wallet");
        return this;  
    }
    public PaginaDePago elegirTarjeta() {
        click("air-method-card");
        return this;  
    }
    public long tarifa() {return cents(text("air-sum-fare-value"));}

    public PaginaDeConfirmacion pagar() {
        click("air-pay");
        return new PaginaDeConfirmacion(driver);
    }
}
    




