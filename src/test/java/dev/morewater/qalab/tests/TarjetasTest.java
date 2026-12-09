package dev.morewater.qalab.tests;

import org.testng.annotations.Test;
import static org.assertj.core.api.Assertions.assertThat;

import dev.morewater.qalab.core.BaseTest;
import dev.morewater.qalab.pages.PaginaDeTarjetas;

public class TarjetasTest extends BaseTest{
    @Test(description = "Guardar una tarjeta y verificar que se muestre en la lista de tarjetas")
    public void guardarTarjeta() {
        
        PaginaDeTarjetas tarjetas = new PaginaDeTarjetas(navegador).abrir().esperarAQueCargue();
        assertThat(tarjetas.noHayTarjetasGuardadas())
            .as("Al empezar hay tarjetas guardadas")
            .isTrue();

        tarjetas.entrarAlFormularioDeTarjeta();
        tarjetas.ingresarTarjeta("4242 4242 4242 4242", "03/07", "379", "Valeria Ocanas");
        tarjetas.guardarTarjeta();
        tarjetas.salirDelFormularioDeTarjeta();

        assertThat(tarjetas.muestraTarjetaGuardada())
            .as("La tarjeta guardada no se muestra en la lista de tarjetas")
            .isTrue();

        assertThat(tarjetas.obtenerUltimosDigitosDeTarjetaGuardada())
            .as("Los ultimos digitos de la tarjeta guardada no coinciden")
            .isEqualTo("•••• 4242");
          
    }
}
