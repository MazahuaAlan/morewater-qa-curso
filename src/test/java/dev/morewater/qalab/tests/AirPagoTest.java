package dev.morewater.qalab.tests;

import dev.morewater.qalab.pages.PaginaDePago;
import dev.morewater.qalab.pages.PaginaDePasajeros;
import dev.morewater.qalab.pages.PaginaDeResultados;

import static org.testng.Assert.assertEquals;
import org.testng.annotations.Test;
import dev.morewater.qalab.pages.PaginaDeConfirmacion;
import static org.testng.Assert.assertTrue;
import static org.testng.Assert.assertNotNull;

import dev.morewater.qalab.pages.PaginaDeAsientos;
import dev.morewater.qalab.pages.PaginaDeBusquedaDeVuelos;
import dev.morewater.qalab.pages.PaginaDeCheckin;

public class AirPagoTest extends BaseTest {
    // Aqui inician todas las pruebas, se lleva el navegador a la pantalla de pago
    // Es temporal el go("/air/payment/") en lo que llega la parte de Angel
    private PaginaDePago llegarHastaElPago() {
        // 1. Busqueda de vuelos
        PaginaDeBusquedaDeVuelos busqueda = new PaginaDeBusquedaDeVuelos(navegador).abrir();
        busqueda.buscarVuelos("GDL", "MTY", "2026-12-30", "1");

        // 2. Resultados: solo vuelos directos, y se elige el primero
        PaginaDeResultados resultados = new PaginaDeResultados(navegador);
        resultados.filtrarSoloDirectos();
        PaginaDePasajeros pasajeros = resultados.seleccionarPrimerVuelo();

        // 3. Datos del pasajero y de contacto
        pasajeros
                .completarDatosPasajero("Jonathan", "Morales", "1993-08-25", "DOC123456", "Sin maleta (solo mano)")
                .completarContacto("jonathan.qa@ejemplo.com", "8112345678");

        // 4. Asiento, y de ahi al pago
        PaginaDeAsientos asientos = pasajeros.continuarAAsientos();
        asientos.seleccionarAsientoPorCodigo("1D").continuarAlPago();

        // 5. Ya estamos en la pantalla de pago: se entrega la pagina para usarla
        return new PaginaDePago(navegador);
    }


    // META 4. El total es igual a la suma del desglose
    @Test
    public void elTotalEsLaSumaDelDesglose() {
        PaginaDePago pago = llegarHastaElPago();

        // Cada valor llega en centavos para sumar sin decimales
        long suma = pago.tarifa() + pago.iva() + pago.tua() + pago.asientosEspacio();

        // Comprueba el valor del total con el valor de la suma que se guardo y si no es
        // igual manda el mensaje de error
        assertEquals(pago.total(), suma, "El total no coincide con la suma del desglose");
    }

    // META 1. pagar con billetera lleva a la confirmacion con el mismo total
    @Test
    public void pagarConBilleteraLlevaALaConfirmacionConElMismoTotal() {
        // Llega al pago y elige la billetera
        PaginaDePago pago = llegarHastaElPago().elegirBilletera();

        // Se guarda el total antes de pagar
        long total = pago.total();
        // Esto nos lleva a la pantalla de confirmacion
        PaginaDeConfirmacion confirmacion = pago.pagar();
        // Comprueba: el total que se muestra con el que se guardo
        assertEquals(confirmacion.total(), total);
    }

    // META 2. El codigo de reserva tiene el formato correcto
    @Test
    public void elCodigoDeReservaTieneLaFormaMWMasCuatroCaracteres() {
        // Realiza todo el proceso llega hasta el pago, elige billetera y paga.
        PaginaDeConfirmacion confirmacion = llegarHastaElPago().elegirBilletera().pagar();
        // se guarda el codigo de reserva
        String codigo = confirmacion.codigoDeReserva();
        // Revisa la forma del codigo sea correcta "MW" y 4 caracteres alfanumericos
        assertTrue(codigo.matches("MW[A-Z0-9]{4}"), "El codigo con forma inesperada: " + codigo);
    }

    // META 3. La reserva pagada aparece en mis viajes
    @Test
    public void laReservaPagadaApareceConfirmadaEnMisViajes() {
        PaginaDeConfirmacion confirmacion = llegarHastaElPago().elegirBilletera().pagar();
        // Guarda el codigo de la reserva
        String codigo = confirmacion.codigoDeReserva();
        // se va a Mis viajes y busca el codigo de la reserva en toda la lista
        String estado = confirmacion.irAMisViajes().estadoDe(codigo);
        // Si no la encuentra manda el mensaje
        assertNotNull(estado, "La reserva " + codigo + " no aparece en mis viajes");
        // Se valida si dice confirmada lo pasamos a minusculas para no fallar por
        // mayusculas
        assertTrue(estado.toLowerCase().contains("confirmada"), "Estado inesperado: " + estado);
    }

    // META 5. El checkin con el codigo y apellido del pasajero aparece el pase de
    // abordar
    @Test
    public void elCheckinConElCodigoYElApellidoMuestraElPase() {
        PaginaDeConfirmacion confirmacion = llegarHastaElPago().elegirBilletera().pagar();
        // Lee ambos datos de la confirmacion antes de pasar a la otra pantalla
        String codigo = confirmacion.codigoDeReserva();
        String apellido = confirmacion.apellidosPasajero();
        // Va al checkin y busca la reserva con el codigo y apellido
        PaginaDeCheckin checkin = confirmacion.irACheckin().buscar(codigo, apellido);
        // Comprueba que aparecio el pase y si falla manda el mensaje con los datos que
        // se usaron para buscar
        assertTrue(checkin.aparecioElPase(),
                "No aparece el pase de abordar. Codigo: " + codigo + " Apellido: " + apellido);
    }

}