package dev.morewater.qalab.tests;

import static org.assertj.core.api.Assertions.assertThat;

//import java.time.LocalDate;

import dev.morewater.qalab.core.BaseTest;
import dev.morewater.qalab.pages.PaginaCare;
import dev.morewater.qalab.pages.PaginaDeAgendaCare;
import dev.morewater.qalab.pages.PaginaDePerfilCare;

import org.testng.annotations.Test;

public class CareTest extends BaseTest {

    @Test(description = "La pantalla de entrada de Care abre sin citas proximas y permite agendar")
    public void pantallaDeEntradaDeCare() {

        PaginaCare care = new PaginaCare(navegador).abrir();

        assertThat(care.estaEnPantalla())
            .as("la pantalla de Care debe estar visible")
            .isTrue();

        assertThat(care.noTieneCitasProximas())
            .as("debe mostrar el aviso de que no hay citas proximas")
            .isTrue();

        assertThat(care.mensajeSinCitas())
            .as("el texto debe indicar que no hay citas proximas")
            .isEqualTo("No tienes citas próximas.");

        assertThat(care.sePuedeAgendarCita())
            .as("el boton para agendar cita debe estar visible")
            .isTrue();
    }

    @Test(description = "Meta 1: Guardar el perfil hace subir el porcentaje desde 0 %")
    public void guardarPerfilSubeElPorcentaje() {
        PaginaDePerfilCare perfil = new PaginaDePerfilCare(navegador).abrir();
        perfil.llenarDatosBasicos(
            "Jorge Lara",
            "1990-05-20",
            "PEGA900520HDFRRN09",
            "O+",
            "Valeria Ocanas",
            "8111111111"
        ).guardar();

        PaginaCare care = new PaginaCare(navegador).abrir();

        assertThat(care.porcentajeDePerfil())
            .as("el porcentaje debe subir desde 0 %")
            .isNotEqualTo("0 %");
    }

    //---------------------------------------------------------------------------------
    private void prepararPerfil() {
        new PaginaDePerfilCare(navegador)
            .abrir()
            .llenarDatosBasicos(
                "Jorge Lara",
                "1990-05-20", //PREPARA Y GUARDA EL PERFIL
                "PEGA900520HDFRRN09",
                "O+",
                "Valeria Ocanas",
                "8111111111"
            )
            .guardar();
    }
    //---------------------------------------------------------------------------------

    @Test(description = "Meta 2: Agendar una cita completa hace que aparezca en Resumen")
    public void agendarCitaCompletaApareceEnResumen() {
        prepararPerfil();

        PaginaDeAgendaCare agenda = new PaginaDeAgendaCare(navegador)
            .abrir()
            .elegirEspecialidadYMedico("Medicina general", 0);

        String hora = agenda.primerHorarioDisponible(1);

        agenda.elegirFechaYHora(1, hora)
            .confirmar("Consulta general de revisión");

        PaginaCare care = new PaginaCare(navegador).abrir();

        assertThat(care.noTieneCitasProximas())
            .as("después de agendar ya no debe mostrar el aviso de sin citas")
            .isFalse();
    }

    @Test(description = "Meta 3: Un horario ya agendado queda deshabilitado")
    public void horarioYaAgendadoQuedaDeshabilitado() {
        prepararPerfil();

        PaginaDeAgendaCare agenda = new PaginaDeAgendaCare(navegador)
            .abrir()
            .elegirEspecialidadYMedico("Medicina general", 0);

        String hora = agenda.primerHorarioDisponible(1);

        agenda.elegirFechaYHora(1, hora)
            .confirmar("Chequeo de rutina");

        PaginaDeAgendaCare agendaDeNuevo = new PaginaDeAgendaCare(navegador)
            .abrir()
            .elegirEspecialidadYMedico("Medicina general", 1);

        assertThat(agendaDeNuevo.horarioDisponible(1, hora))
            .as("el horario " + hora + " ya debe estar ocupado y deshabilitado")
            .isFalse();
    }

    @Test(description = "Meta 4: Agregar dos alergias deja dos renglones en la lista")
    public void agregarDosAlergiasDejaDosRenglones() {
        PaginaDePerfilCare perfil = new PaginaDePerfilCare(navegador).abrir();
        perfil.agregarAlergia("Pollo")
              .agregarAlergia("Chocolate");

        assertThat(perfil.cuantasAlergiasHay())
            .as("deben aparecer 2 alergias agregadas")
            .isEqualTo(2);
    }

    @Test(description = "Meta 5: Cambiar rol a medico abre la vista de medico sin prohibido")
    public void cambiarRolAMedicoAbreVistaDeMedico() {
        PaginaCare care = new PaginaCare(navegador).abrir();
        care.cambiarRol("Médico")
            .abrirVistaDeMedico();

        assertThat(care.muestraAccesoProhibido())
            .as("no debe mostrar el mensaje de acceso prohibido (care-forbidden)")
            .isFalse();
    }

    

}