package dev.morewater.qalab.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PaginaDeConfirmacion extends BasePage {

    public PaginaDeConfirmacion(WebDriver driver) {
        super(driver);
    }
    public String codigoDeReserva() { 
        return text("air-booking-code"); 
    }
    public long Total() { 
        return cents(text("air-sum-total")); 
    }
    public String apellidosPasajero() { 
        String texto = text("air-conf-passenger-0");
        String nombre = texto.split("·")[0].trim();
        String[] partes = nombre.split("\\s+");
        return partes[partes.length - 1];
    }
    public PaginaDeViajes irAMisViajes() {
        click("air-conf-my-trips");
        return new PaginaDeViajes(driver);
    
}


}