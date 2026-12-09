package dev.morewater.qalab.tests;

import org.testng.annotations.Test;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.Set;

import dev.morewater.qalab.core.BaseTest;
import dev.morewater.qalab.pages.PaginaDeTransferencia;
import dev.morewater.qalab.pages.PaginaDeMensajes;
import dev.morewater.qalab.pages.PaginaDeComprobante;

public class TransferenciaTest extends BaseTest {
    @Test(description = "Realizar una transferencia completa")
    public void traspasaEntreCuentasPropias() {

        PaginaDeTransferencia transferencia = new PaginaDeTransferencia(navegador).abrir().esperarAQueCargue();
        //Transferir - paso 1 (Datos)
        transferencia.capturarDatos("Ana Torres · Banco Nimbo ···5675", "70", "Pago comida");

        //Transferir - paso 2 (Confirmar)
        assertThat(transferencia.obtenerNombreBeneficiario())
            .as("El nombre del beneficiario no coincide")
            .isEqualTo("Ana Torres");

        assertThat(transferencia.obtenerClabe())
            .as("No se muestra la CLABE del beneficiario")
            .isNotEmpty();

        assertThat(transferencia.obtenerMonto())
            .as("El monto no coincide")
            .isEqualTo("$70.00");

        assertThat(transferencia.obtenerComision())
            .as("No se muestra la comisión")
            .isEqualTo("$0.00");

        assertThat(transferencia.obtenerConcepto())
            .as("El concepto no coincide")
            .isEqualTo("Pago comida");

        transferencia.confirmarDatos();


        //Transferir - paso 3 (Código)
        // Guardar la ventana original de transferencia
        String ventanaTransferencia = navegador.getWindowHandle();

        // Guardar las ventanas que existen antes del clic
        Set<String> ventanasAntes = navegador.getWindowHandles();
        
        transferencia.abrirMensajes();

        // Esperar y cambiar a la nueva pestaña
        for (String ventana : navegador.getWindowHandles()) {
        if (!ventanasAntes.contains(ventana)) {
            navegador.switchTo().window(ventana);
            break;
            }
        }

        //Espera a que cargue pagina de mensajes y lee el código del SMS
        PaginaDeMensajes mensajes = new PaginaDeMensajes(navegador);
        mensajes.esperarAQueCargue();

        String codigo = mensajes.obtenerCodigo();

        // Regresar a la pestaña de transferencia
        navegador.switchTo().window(ventanaTransferencia);

        // Ingresar y verificar el código
        transferencia.ingresarCodigo(codigo);
        transferencia.verificarEnviarCodigo();

        PaginaDeComprobante comprobante = new PaginaDeComprobante(navegador).esperarAQueCargue();

        assertThat(comprobante.transferenciaExitosa())
            .as("El mensaje de exito no coincide")
            .isEqualTo("Transferencia enviada");

        assertThat(comprobante.muestraFolioTransferencia())
            .as("No se muestra el folio de la transferencia")
            .isTrue();

        comprobante.volverAlResumen();
    }
}
