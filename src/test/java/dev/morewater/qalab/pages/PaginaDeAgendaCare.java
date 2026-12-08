package dev.morewater.qalab.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class PaginaDeAgendaCare extends BasePage {

    public PaginaDeAgendaCare(WebDriver navegador) {
        super(navegador);
    }

    public PaginaDeAgendaCare abrir() {
        go("/care/book/");
        visible("care-step1");
        return this;
    }

    public PaginaDeAgendaCare elegirEspecialidadYMedico(String especialidad, int posicionMedico) {
        new Select(visible("care-specialty")).selectByVisibleText(especialidad);
        visible(By.cssSelector("[data-test^='care-doctor-']"));
        List<WebElement> medicos = driver.findElements(By.cssSelector("[data-test^='care-doctor-']"));
        medicos.get(posicionMedico).click();
        click("care-step1-next");
        visible("care-step2");
        return this;
    }

    public PaginaDeAgendaCare elegirDiaPorPosicion(int posicion) {
        visible(By.cssSelector("[data-test^='care-date-']"));
        List<WebElement> dias = driver.findElements(By.cssSelector("[data-test^='care-date-']"));
        dias.get(posicion).click();
        return this;
    }

    public String primerHorarioDisponible(int posicionDia) {
        elegirDiaPorPosicion(posicionDia);
        WebElement libre = visible(By.cssSelector("[data-test^='care-slot-']:not(:disabled)"));
        return libre.getText().trim();
    }

    public PaginaDeAgendaCare elegirFechaYHora(int posicionDia, String hora) {
        elegirDiaPorPosicion(posicionDia);
        click("care-slot-" + hora);
        click("care-step2-next");
        visible("care-step3");
        return this;
    }

    public boolean horarioDisponible(int posicionDia, String hora) {
        elegirDiaPorPosicion(posicionDia);
        return visible("care-slot-" + hora).isEnabled();
    }

    public PaginaDeAgendaCare confirmar(String motivo) {
        type("care-reason", motivo);
        long antes = calls();
        click("care-confirm");
        waitForCallsAfter(antes);
        return this;
    }
}