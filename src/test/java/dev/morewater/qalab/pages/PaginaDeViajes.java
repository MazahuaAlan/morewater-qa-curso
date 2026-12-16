package dev.morewater.qalab.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PaginaDeViajes extends BasePage {
//CONSTRUCTOR: recibe el navegador y se lo pasa a BasePage.
    public PaginaDeViajes(WebDriver driver) {
        super(driver);
    }
    // Encuentra el renglón de UNA reserva por su código.
    // Es privado porque solo lo usan estadoDe() y cancelar().
    private WebElement viaje(String codigo){
        //Espera a que la lista aparezca si no puede traer una lista vacia
        visible("air-trips");
        //Recorre todos los renglones de las reservas uno por uno
        for (WebElement viaje : driver.findElements(t("air-trips"))) {
            //lee el codigo dentro del renglon
            String codigoViaje = viaje.findElement(t("air-trip-code")).getText().trim();
            //Si es el codigo que se busca, regresa ese renglon y termina
            if (codigoViaje.equals(codigo)) {
                return viaje;
            }
        }
        return null;
    }
    //Leer el estado de una reserva por su codigo. Regresa null si no la encuentra.
    public String estadoDe(String codigo) {
        WebElement viaje = viaje(codigo);
        if (viaje == null) return null;
        return viaje.findElement(t("air-trip-status")).getText().trim();
    }
    //Cancelar una reserva por su codigo. Hace click en el boton de cancelar.
    public void Cancelar (String codigo) {
        viaje(codigo).findElement(t("air-cancel")).click();     
    }
    

    }
