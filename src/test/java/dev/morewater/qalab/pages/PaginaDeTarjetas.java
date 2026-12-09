package dev.morewater.qalab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PaginaDeTarjetas extends BasePage {

    public PaginaDeTarjetas(WebDriver driver) {
        super(driver);
    }
    
    public PaginaDeTarjetas abrir() {
        go("/bank/cards/");
        return this;
    }

    
    public boolean estaEnPantalla() {
        return present("bank-no-cards");   
    }

    /** Espera a que cargue pagina antes de dejar seguir al test. */
    public PaginaDeTarjetas esperarAQueCargue() {
        visible("bank-no-cards");
        return this;
    }

    public PaginaDeTarjetas entrarAlFormularioDeTarjeta() {
        WebElement iframe = driver.findElement(
            By.cssSelector("[data-test='bank-card-iframe']"));
        
        driver.switchTo().frame(iframe);
        return this;
    }

    public PaginaDeTarjetas ingresarTarjeta(String numeroTarjeta, String fechaExpiracion, String cvv, String nombreEnTarjeta){
        type("card-number", numeroTarjeta);
        type("card-exp", fechaExpiracion);
        type("card-cvv", cvv);
        type("card-name", nombreEnTarjeta);
        
        return this;
    }

    public PaginaDeTarjetas guardarTarjeta() {
        click("card-submit");
        return this;
    }

    public PaginaDeTarjetas salirDelFormularioDeTarjeta() {
        driver.switchTo().defaultContent();
        return this;
    }
    
    public boolean muestraTarjetaGuardada() {
        return present("bank-card-0");
    }

    public String obtenerUltimosDigitosDeTarjetaGuardada() {
        return text("bank-card-last4-0");
    }

    public boolean noHayTarjetasGuardadas() {
        return present("bank-no-cards");
    }
}
