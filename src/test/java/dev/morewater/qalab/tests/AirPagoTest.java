package dev.morewater.qalab.tests;
import dev.morewater.qalab.pages.PaginaDePago;
import static org.testng.Assert.assertEquals;
import org.testng.annotations.Test;
import dev.morewater.qalab.pages.PaginaDeConfirmacion;
import static org.testng.Assert.assertTrue;
import static org.testng.Assert.assertNotNull;
import dev.morewater.qalab.pages.PaginaDeCheckin;


public class AirPagoTest extends BaseTest {

    private PaginaDePago llegarHastaElPago() {
        PaginaDePago pago = new PaginaDePago(navegador);
        pago.go("/air/payment/");
        return pago;
    }
    @Test
    public void elTotalEsLaSumaDelDesgloce() {
        PaginaDePago pago = llegarHastaElPago();

        long suma = pago.tarifa() + pago.iva() + pago.tua() + pago.asientos() + pago.asientosEspacio();
        assertEquals(pago.total(), suma, "El total no coincide con la suma del desgloce");
    }
    @Test
    public void pagarConBilletera() {
        PaginaDePago pago = llegarHastaElPago().elegirBilletera();
        long total = pago.total();
        PaginaDeConfirmacion confirmacion = pago.pagar();
        assertEquals(confirmacion.Total(), total);
    }
    @Test
    public void elCodigoDeReservaCumple() {
        PaginaDeConfirmacion confirmacion = llegarHastaElPago().elegirBilletera().pagar();
        String codigo = confirmacion.codigoDeReserva();
        assertTrue(codigo.matches("MW-[A-Z0-9]{4}"), "El codigo con forma esperada: "+codigo);
}
    @Test
    public void laReverbaApagadaApareceEnMisViajes() {
        PaginaDeConfirmacion confirmacion = llegarHastaElPago().elegirBilletera().pagar();
        String codigo = confirmacion.codigoDeReserva();
        String estado = confirmacion.irAMisViajes().estadoDe(codigo);
        assertNotNull(estado, "La reserva"+codigo+" no aparece en mis viajes");
        assertTrue(estado.toLowerCase().contains("pagada"), "Estado inesperado: "+estado);
}
    @Test
    public void checkinConElCodigoYApellido(){
        PaginaDeConfirmacion confirmacion = llegarHastaElPago().elegirBilletera().pagar();
        String codigo = confirmacion.codigoDeReserva();
        String apellido = confirmacion.apellidosPasajero();
        PaginaDeCheckin checkin = confirmacion.irACheckin().buscar(codigo, apellido);
        
        assertTrue(checkin.aparecioElPase(), "No aparece el pase de abordar. Codigo: "+codigo+" Apellido: "+apellido);
    }



}