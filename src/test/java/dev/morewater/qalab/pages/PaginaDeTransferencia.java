package dev.morewater.qalab.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import static org.assertj.core.api.Assertions.assertThat;

public class PaginaDeTransferencia extends BasePage {
     public PaginaDeTransferencia(WebDriver driver) {
        super(driver);
    }
    
    public PaginaDeTransferencia abrir() {
        go("/bank/transfer/");
        return this;
    }
    
    public boolean estaEnPantalla() {
        return present("bank-transfer-form");   
    }

    /** Espera a que se muestre el formulario de transferencia en pantalla antes de dejar seguir al test. */
    public PaginaDeTransferencia esperarAQueCargue() {
        visible("bank-beneficiary");
        return this;
    }

    public PaginaDeTransferencia capturarDatos(String beneficiario, String monto, String concepto) {
        new Select(visible("bank-beneficiary")).selectByVisibleText(beneficiario);
        type("bank-amount", monto);
        type("bank-concept", concepto);
        click("bank-transfer-next");
        return this;
    }

    public boolean muestraPasos() {
        return present("bank-steps");
    }

    public PaginaDeTransferencia confirmarDatos(String beneficiario, String monto, String concepto) {
        assertThat(text("bank-confirm-name"))
            .as("El nombre del beneficiario no coincide")
            .isEqualTo(beneficiario);
        assertThat(text("bank-confirm-clabe"))
            .as("No se muestra la CLABE del beneficiario")
            .isNotEmpty();
        assertThat(text("bank-confirm-amount"))
            .as("El monto no coincide")
            .isEqualTo(monto);
        assertThat(text("bank-confirm-fee"))
            .as("No se muestra la comisión")
            .isNotEmpty();
        assertThat(text("bank-confirm-concept"))
            .as("El concepto no coincide")
            .isEqualTo(concepto);
        click("bank-send-code");
        return this;
    }

    //Transferir - paso 2 (Confirmar)
    public String obtenerNombreBeneficiario() {
        return text("bank-confirm-name");
    }

    public String obtenerClabe() {
        return text("bank-confirm-clabe");
    }

    public String obtenerMonto() {
        return text("bank-confirm-amount");
    }

    public String obtenerComision() {
        return text("bank-confirm-fee");
    }

    public String obtenerConcepto() {
        return text("bank-confirm-concept");
    }

    public PaginaDeTransferencia confirmarDatos() {
        click("bank-send-code");
        return this;
    }

    public PaginaDeTransferencia editarDatos() {
        click("bank-edit");
        return this;
    }


    //Transferir - paso 3 (Código)
    public PaginaDeTransferencia abrirMensajes() {
        click("bank-open-messages");
        return this;
    }

    public PaginaDeTransferencia ingresarCodigo(String codigo) {
        visible("bank-otp");
        type("bank-otp", codigo);
        return this;
    }

    public PaginaDeTransferencia verificarEnviarCodigo() {
        click("bank-otp-submit");
        return this;
    }

    public PaginaDeTransferencia reenviarCodigo() {
        click("bank-resend");
        return this;
    }

}
