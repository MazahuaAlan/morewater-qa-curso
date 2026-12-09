package dev.morewater.qalab.pages;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PaginaDeMensajes extends BasePage {
    
     public PaginaDeMensajes(WebDriver driver) {
        super(driver);
    }
    
    public PaginaDeMensajes abrir() {
        go("/bank/messages/");
        return this;
    }
    
    public boolean estaEnPantalla() {
        return present("sms-item-0");   
    }

     /** Espera a que se muestre el mensaje sms en pantalla antes de dejar seguir al test. */
    public PaginaDeMensajes esperarAQueCargue() {
        visible("sms-text-0");
        return this;
    }
 
    //ultimo mensaje sms completo
    public String obtenerMensajeSms(){
        return text("sms-text-0");
    }
    
    //ultimo mensaje sms, solo el codigo de 6 digitos
    public String obtenerCodigo() {
        String mensaje = obtenerMensajeSms();

        Pattern patron = Pattern.compile("\\b\\d{6}\\b");
        Matcher matcher = patron.matcher(mensaje);

        if (matcher.find()) {
            return matcher.group();
        }

        throw new RuntimeException("No se encontró el código de seis dígitos");
    }

    public int cantidadMensajes() {
        return driver.findElements(
            By.cssSelector("[data-test^='sms-item-']")).size();    
    }
}

