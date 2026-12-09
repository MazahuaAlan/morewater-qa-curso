package dev.morewater.qalab.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PaginaDePago extends BasePage {

    public PaginaDePago(WebDriver driver) {
        super(driver);
    }
    //Elegir metodo de pago Billetera. Retorna This porque seguimos en la misma pagina.
    public PaginaDePago elegirBilletera() {
        click("air-method-wallet");
        return this;
    }
    //Elegir metodo de pago tarjeta. Retorna This porque seguimos en la misma pagina.
    public PaginaDePago elegirTarjeta(){
        click("air-method-card");
        return this;
    }
    //Leer las cantidades de la pantalla de pago. Retorna el valor en centavos.
    public long tarifa() {return cents(text("air-sum-fare-value"));}
    public long iva() {return cents(text("air-sum-iva-value"));}
    public long tua() {return cents(text("air-sum-tua-value"));}
    public long asientos() {return cents(text("air-sum-seats"));}
    public long total() {return cents(text("air-sum-total"));}
    public long asientosEspacio() {return cents(text("air-sum-legroom-value"));}

    //Hacer click en el boton de pagar. Cambia de pantalla por eso regresa otra pagina.
    public PaginaDeConfirmacion pagar() {
        click("air-pay");
        return new PaginaDeConfirmacion(driver);
    }
|
}
