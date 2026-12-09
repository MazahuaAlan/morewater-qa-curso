package dev.morewater.qalab.tests;
import org.testng.annotations.Test;
import static org.assertj.core.api.Assertions.assertThat;

import dev.morewater.qalab.core.BaseTest;
import dev.morewater.qalab.pages.PaginaDeBanco;

public class BancoTest extends BaseTest {
    @Test(description = "Traspaso entre cuentas propias y actualizacion de saldos en cuentas")
    public void traspasaEntreCuentasPropias() {

        PaginaDeBanco banco = new PaginaDeBanco(navegador).abrir().esperarAQueCargue();
        long saldoPrincipalAntes = banco.saldoCuentaPrincipal();
        long saldoAhorroAntes = banco.saldoCuentaAhorro();
        banco.traspasar("100", "De cuenta MoreWater a ahorro");

        assertThat(banco.saldoCuentaPrincipal())
            .as("La cuenta principal no bajó 100 pesos")
            .isEqualTo(saldoPrincipalAntes - 10_000L); // 100 pesos = 10,000 centavos
       
        assertThat(banco.saldoCuentaAhorro())
            .as("La cuenta de ahorro no subió 100 pesos")
            .isEqualTo(saldoAhorroAntes + 10_000L); // 100 pesos = 10,000 centavos
        
    }
}
