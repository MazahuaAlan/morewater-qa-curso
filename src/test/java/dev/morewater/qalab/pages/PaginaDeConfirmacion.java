package dev.morewater.qalab.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PaginaDeConfirmacion extends BasePage {

    public PaginaDeConfirmacion(WebDriver driver) {
        super(driver);
    }
    //Lee el codigo de reserva
    public String codigoDeReserva() { 
        return text("air-booking-code"); 
    }
    //lee el total cobrado 
    public long Total() { 
        return cents(text("air-sum-total")); 
    }
    //Aqui se saca el apellido del pasajero
    public String apellidosPasajero() { 
        String texto = text("air-conf-passenger-0"); //Nombre Apellido · Asiento 1A
        String nombre = texto.split("·")[0].trim();     //corta en el punto y toma la primera parte
        String[] partes = nombre.split("\\s+");         //Separa en espacios 
        return partes[partes.length - 1];                     //Toma la ultima parte que es el apellido
    }
    //Ir a mis viajes. Cambia otra pantalla por eso regresa otra pagina.
    public PaginaDeViajes irAMisViajes() {
        click("air-conf-my-trips");
        return new PaginaDeViajes(driver);
    
   }
   // ir al check-in. Cambia otra pantalla por eso regresa otra pagina.
    public PaginaDeCheckin irACheckin() {
        click("air-go-checkin");
        return new PaginaDeCheckin(driver);

    }
}