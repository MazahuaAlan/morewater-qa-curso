package dev.morewater.qalab.tests;
import org.testng.annotations.Test;
import static org.assertj.core.api.Assertions.assertThat;

import dev.morewater.qalab.core.BaseTest;
import dev.morewater.qalab.pages.PaginaDeMovimientos;

public class MovimientosTest extends BaseTest {
    @Test(description = "Buscar un concepto en la lista de movimientos")
    public void buscaMovimientos() {
        PaginaDeMovimientos movimientos = new PaginaDeMovimientos(navegador).abrir().esperarAQueCargue();
        
        String categoria = "Farmacia";
        movimientos.buscar(categoria);
     
        int cantidadPaginas = movimientos.cantidadPaginas();
        System.out.println("Cantidad de páginas: " + cantidadPaginas);

        for (int pagina = 0; pagina < cantidadPaginas; pagina++) {
            int cantidadMovimientos = movimientos.cantidadMovimientos();

            for (int i = 0; i < cantidadMovimientos; i++) {
                assertThat(movimientos.obtenerConcepto(String.valueOf(i)))
                    .as("El concepto " + i + " no coincide con la búsqueda en la página " + (pagina + 1))
                    .containsIgnoringCase(categoria);
            }

            if (pagina < cantidadPaginas-1 && movimientos.puedeAvanzarPagina()) {
                movimientos.siguientePagina();
            }
        }
        
    }
    

    @Test(description = "Ordenar lista de movimientos por cargo")
    public void ordenaMovimientos() {
        PaginaDeMovimientos movimientos = new PaginaDeMovimientos(navegador).abrir().esperarAQueCargue();
        String primerConceptoAntes = movimientos.obtenerConcepto("0");
        String primerCargoAntes = movimientos.obtenerCargo("0");

        System.out.println("Primer concepto antes de ordenar: " + primerConceptoAntes);
        System.out.println("Primer cargo antes de ordenar: " + primerCargoAntes);

        movimientos.ordenarPorCargo();

        String primerConceptoDespues = movimientos.obtenerConcepto("0");
        String primerCargoDespues = movimientos.obtenerCargo("0");
        String primerAbonoDespues = movimientos.obtenerAbono("0");

        System.out.println("Primer concepto después de ordenar: " + primerConceptoDespues);
        System.out.println("Primer cargo después de ordenar: " + primerCargoDespues);
        System.out.println("Primer abono después de ordenar: " + primerAbonoDespues);

        assertThat(primerCargoDespues)
            .as("El primer cargo después de ordenar no es mayor o igual al primer cargo antes de ordenar")
            .isNotEqualTo(primerCargoAntes);


        double abono = Double.parseDouble(
            primerAbonoDespues.replaceAll("[^0-9.]", "")
        );

        assertThat(abono)
            .as("No tiene abono después de ordenar")
            .isGreaterThan(0);
    }
}
