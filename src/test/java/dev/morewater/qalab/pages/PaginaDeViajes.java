package dev.morewater.qalab.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PaginaDeViajes extends BasePage {

    public PaginaDeViajes(WebDriver driver) {
        super(driver);
    }
    private WebElement viaje(String codigo){
        visible("air-trip)");
        for (WebElement viaje : driver.findElements(t("air-trip"))) {
            String codigoViaje = viaje.findElement(t("air-trip-code")).getText().trim();
            if (codigoViaje.equals(codigo)) {
                return viaje;
            }
        }
        return null;
    }
    public String estadoDe(String codigo) {
        WebElement viaje = viaje(codigo);
        if (viaje == null) return null;
        return viaje.findElement(t("air-trip-status")).getText().trim();
    }
    public void Cancelar (String codigo) {
        viaje(codigo).findElement(t("air-cancel")).click();     
    }
    

    }
