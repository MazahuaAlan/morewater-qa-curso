package dev.morewater.qalab.pages;

import org.openqa.selenium.WebDriver;

public class PaginaDeAsientos extends BasePage {

    private static final String MAPA_ASIENTOS = "air-seatmap";
    private static final String RESUMEN_SELECCION = "air-seat-summary";
    private static final String BOTON_CONTINUAR_PAGO = "air-seats-next";

    public PaginaDeAsientos(WebDriver driver) {
        super(driver);
    }

    public boolean estaEnPantalla() {
        return visible(MAPA_ASIENTOS).isDisplayed() && visible(RESUMEN_SELECCION).isDisplayed();
    }

    public PaginaDeAsientos seleccionarAsientoPorCodigo(String codigoAsiento) {
        click("seat-" + codigoAsiento);
        return this;
    }

    public void continuarAlPago() {
        click(BOTON_CONTINUAR_PAGO);
    }
}