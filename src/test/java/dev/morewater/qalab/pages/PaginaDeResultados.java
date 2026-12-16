package dev.morewater.qalab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PaginaDeResultados extends BasePage {

    private static final String FILTRO_DIRECTOS = "air-filter-direct";
    private static final String SELECCIONAR_PRIMER_VUELO = "air-select-0";
    private static final By TARJETAS_VUELO = By.cssSelector("[data-test^='air-flight-']");

    public PaginaDeResultados(WebDriver driver) {
        super(driver);
    }

    public boolean estaEnPantalla() {
        return visible(FILTRO_DIRECTOS).isDisplayed();
    }

    public PaginaDeResultados filtrarSoloDirectos() {
        click(FILTRO_DIRECTOS);
        return this;
    }

    public int contarVuelosMostrados() {
        visible(SELECCIONAR_PRIMER_VUELO);
        return cuantos(TARJETAS_VUELO);
    }

    public PaginaDePasajeros seleccionarPrimerVuelo() {
        click(SELECCIONAR_PRIMER_VUELO);
        return new PaginaDePasajeros(driver);
    }
}