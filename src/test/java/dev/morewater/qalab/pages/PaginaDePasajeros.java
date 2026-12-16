package dev.morewater.qalab.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class PaginaDePasajeros extends BasePage {

    private static final String FORMULARIO_PASAJEROS = "air-passengers-form";
    private static final String CAMPO_NOMBRE = "air-first-0";
    private static final String CAMPO_APELLIDOS = "air-last-0";
    private static final String CAMPO_FECHA_NACIMIENTO = "air-birth-0";
    private static final String CAMPO_DOCUMENTO = "air-doc-0";
    private static final String SELECT_EQUIPAJE = "air-bag-0";
    private static final String CAMPO_CORREO = "air-email";
    private static final String CAMPO_TELEFONO = "air-phone";
    private static final String BOTON_CONTINUAR_ASIENTOS = "air-passengers-next";

    public PaginaDePasajeros(WebDriver driver) {
        super(driver);
    }

    public boolean estaEnPantalla() {
        return visible(FORMULARIO_PASAJEROS).isDisplayed();
    }

    public PaginaDePasajeros completarDatosPasajero(
            String nombre,
            String apellidos,
            String fechaNacimientoIso,
            String documento,
            String opcionEquipajeVisible) {
        type(CAMPO_NOMBRE, nombre);
        type(CAMPO_APELLIDOS, apellidos);
        setDate(CAMPO_FECHA_NACIMIENTO, fechaNacimientoIso);
        type(CAMPO_DOCUMENTO, documento);
        new Select(visible(SELECT_EQUIPAJE)).selectByVisibleText(opcionEquipajeVisible);
        return this;
    }

    public PaginaDePasajeros completarContacto(String correo, String telefono) {
        type(CAMPO_CORREO, correo);
        type(CAMPO_TELEFONO, telefono);
        return this;
    }

    public PaginaDeAsientos continuarAAsientos() {
        click(BOTON_CONTINUAR_ASIENTOS);
        return new PaginaDeAsientos(driver);
    }
}