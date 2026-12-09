package dev.morewater.qalab.tests;

import static org.assertj.core.api.Assertions.assertThat;

import dev.morewater.qalab.core.BaseTest;
import dev.morewater.qalab.pages.PaginaDeCare;
import org.testng.annotations.Test;

public class CareTest extends BaseTest {

    @Test(description = "Care abre y muestra el resumen inicial del paciente")
    public void elResumenDeCareAbre() {

        PaginaDeCare care = new PaginaDeCare(navegador).abrir();

        assertThat(care.estaEnPantalla())
            .as("tiene que verse el resumen de Care")
            .isTrue();
            pausa();

        assertThat(care.porcentajeDelPerfil())
            .as("porcentaje inicial del perfil")
            .isZero();
            pausa();

        assertThat(care.noHayCitasProximas())
            .as("al empezar no hay citas proximas")
            .isTrue();
            pausa();

        assertThat(care.rolActual())
            .as("rol con el que se entra")
            .isEqualTo("Paciente");
            pausa();
    }
    // TEMPORAL: solo para ver la prueba
private void pausa() {
    try {
        Thread.sleep(2000);
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    }
}
}
