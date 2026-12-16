package dev.morewater.qalab.tests;

import static org.assertj.core.api.Assertions.assertThat;

import dev.morewater.qalab.core.BaseTest;
import dev.morewater.qalab.pages.PaginaDeAsientos;
import dev.morewater.qalab.pages.PaginaDeBusquedaDeVuelos;
import dev.morewater.qalab.pages.PaginaDePasajeros;
import dev.morewater.qalab.pages.PaginaDeResultados;
import org.testng.annotations.Test;

public class AirFlujoTest extends BaseTest {

    @Test(description = "Busca vuelos, filtra directos, llena pasajero y asiento hasta llegar a pago")
    public void llegarHastaElPagoConVueloDirecto() {
        PaginaDeBusquedaDeVuelos busqueda = new PaginaDeBusquedaDeVuelos(navegador).abrir();
        assertThat(busqueda.estaEnPantalla())
                .as("La pantalla de búsqueda de vuelos debe mostrarse")
                .isTrue();

        busqueda.buscarVuelos(
                "GDL",
                "MTY",
                "2026-12-30",
                "1");

        PaginaDeResultados resultados = new PaginaDeResultados(navegador);
        assertThat(resultados.estaEnPantalla())
                .as("La pantalla de resultados debe mostrarse")
                .isTrue();

        resultados.filtrarSoloDirectos();
        assertThat(resultados.contarVuelosMostrados())
                .as("Debe haber al menos un vuelo mostrado tras filtrar directos")
                .isGreaterThan(0);

        PaginaDePasajeros pasajeros = resultados.seleccionarPrimerVuelo();
        assertThat(pasajeros.estaEnPantalla())
                .as("La pantalla de datos de pasajeros debe mostrarse")
                .isTrue();

        pasajeros
                .completarDatosPasajero(
                        "Angel",
                        "Martinez",
                        "1993-08-25",
                        "DOC123456",
                        "Sin maleta (solo mano)")
                .completarContacto("angel.qa@ejemplo.com", "8112345678");

        PaginaDeAsientos asientos = pasajeros.continuarAAsientos();
        assertThat(asientos.estaEnPantalla())
                .as("La pantalla de selección de asientos debe mostrarse")
                .isTrue();

        asientos
                .seleccionarAsientoPorCodigo("1D")
                .continuarAlPago();
    }
}