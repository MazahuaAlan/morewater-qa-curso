package dev.morewater.qalab.pages;

import org.openqa.selenium.WebDriver;

public class PaginaDeBusquedaDeVuelos extends BasePage {

    private static final String RUTA_BUSQUEDA = "/air/";
    private static final String FORMULARIO_BUSQUEDA = "air-search-form";
    private static final String CAMPO_ORIGEN = "air-origin";
    private static final String CAMPO_DESTINO = "air-destination";
    private static final String CAMPO_FECHA = "air-date";
    private static final String SELECT_PASAJEROS = "air-pax";
    private static final String BOTON_BUSCAR = "air-search-submit";
    private static final String BOTON_INTERCAMBIAR = "air-swap";

    public PaginaDeBusquedaDeVuelos(WebDriver driver) {
        super(driver);
    }

    public PaginaDeBusquedaDeVuelos abrir() {
        go(RUTA_BUSQUEDA);
        return this;
    }

    public boolean estaEnPantalla() {
        return visible(FORMULARIO_BUSQUEDA).isDisplayed();
    }

    public PaginaDeBusquedaDeVuelos buscarVuelos(
            String origen,
            String destino,
            String fechaIso,
            String pasajeros) {
        type(CAMPO_ORIGEN, origen);
        type(CAMPO_DESTINO, destino);
        setDate(CAMPO_FECHA, fechaIso);
        select(SELECT_PASAJEROS, pasajeros);
        click(BOTON_BUSCAR);
        return this;
    }

    public PaginaDeBusquedaDeVuelos intercambiarOrigenYDestino() {
        click(BOTON_INTERCAMBIAR);
        return this;
    }

    public String llegarHastaElPago(
            String origen,
            String destino,
            String fechaIso,
            String pasajeros,
            String nombre,
            String apellidos,
            String fechaNacimientoIso,
            String documento,
            String opcionEquipajeVisible,
            String correo,
            String telefono,
            String codigoAsiento) {
        abrir();
        buscarVuelos(origen, destino, fechaIso, pasajeros);

        PaginaDeResultados resultados = new PaginaDeResultados(driver);
        resultados.filtrarSoloDirectos();
        PaginaDePasajeros pasajerosPage = resultados.seleccionarPrimerVuelo();

        pasajerosPage
                .completarDatosPasajero(
                        nombre,
                        apellidos,
                        fechaNacimientoIso,
                        documento,
                        opcionEquipajeVisible)
                .completarContacto(correo, telefono);

        PaginaDeAsientos asientosPage = pasajerosPage.continuarAAsientos();
        asientosPage
                .seleccionarAsientoPorCodigo(codigoAsiento)
                .continuarAlPago();

        return driver.getCurrentUrl();
    }
}