package dev.morewater.qalab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.WebElement;

import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PaginaDePerfilCare extends BasePage{

    public PaginaDePerfilCare(WebDriver navegador){
        super(navegador);
    }

    public PaginaDePerfilCare abrir(){
        go("/care/profile/");
        visible("care-profile-form");
        return this;
    }

    public PaginaDePerfilCare llenarDatosBasicos(String nombre, String fechaAAAAMMDD, String curp,
                                                 String tipoSangre, String contacto, String telefono) {
        type("care-name", nombre);
        setDate("care-birth", fechaAAAAMMDD);
        click("care-sex-h");
        type("care-curp", curp);

        new Select(visible("care-blood")).selectByVisibleText(tipoSangre);

        type("care-emergency-name", contacto);
        type("care-emergency-phone", telefono);
        click("care-consent");
        return this;
    }

    public PaginaDePerfilCare guardar(){
        driver.findElement(By.cssSelector("[data-test='care-save']")).click();
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[normalize-space()='Perfil guardado.']")));
        return this;
    }

    public PaginaDePerfilCare agregarAlergia(String alergia) {
        driver.findElement(By.cssSelector("[data-test='care-allergy-input']")).sendKeys(alergia);
        driver.findElement(By.cssSelector("[data-test='care-allergy-add']")).click();
        return this;
    }

    public int cuantasAlergiasHay() {
        return driver.findElements(By.cssSelector("[data-test='care-allergies'] > *")).size();
    }
    
}
