package dev.morewater.qalab.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class PaginaDeCheckin extends BasePage {

    public PaginaDeCheckin(WebDriver driver) {
        super(driver);
    }
    public PaginaDeCheckin buscar(String codigo, String apellidos) {
        type("air-checkin-code", codigo);
        type("air-checkin-last", apellidos);
        click("air-checkin-find");
        return this;
    }
    public boolean aparecioElPase() {
        try {
            visible("air-checkin-result");
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    public String estado(){return text("air-checkin-status"); }

    public PaginaDeCheckin hacerCheckin() {
        click("air-checkin-do");
        return this;
    }

    }