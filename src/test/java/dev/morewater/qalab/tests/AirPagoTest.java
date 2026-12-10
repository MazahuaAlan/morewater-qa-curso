package dev.morewater.qalab.tests;
import dev.morewater.qalab.pages.PaginaDePago;
import static org.testng.Assert.assertEquals;
import org.testng.annotations.Test;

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
    
}
