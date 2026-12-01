package com.pichincha.steps;

import io.cucumber.java.AfterStep;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.actions.Scroll;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.pichincha.tasks.Acciones.*;
import static com.pichincha.ui.Simulador.*;
import static net.serenitybdd.screenplay.abilities.BrowseTheWeb.as;
import static org.junit.Assert.*;

public class SimulacionSteps {
    private Actor persona;

    @Dado("que la persona abre el simulador")
    public void abrirSimulador() {
        OnStage.setTheStage(new OnlineCast());
        persona = OnStage.theActorCalled("Persona");
        persona.attemptsTo(abrir());
        seccion("Tu proyecto de vivienda");
    }

    @Entonces("no puede continuar sin completar el proyecto")
    public void proyectoObligatorio() {
        assertFalse("Siguiente debe estar deshabilitado", SIGUIENTE.resolveFor(persona).isEnabled());
    }

    @Cuando("registra el proyecto {string}, {string} en {string}")
    public void proyecto(String solicitud, String vivienda, String ciudad) {
        persona.attemptsTo(clic(opcion(solicitud)), clic(opcion(vivienda)), seleccionar(ciudad), clic(SIGUIENTE));
        seccion("Tu situación financiera");
    }

    @Cuando("registra sus finanzas como {string}")
    public void finanzas(String empleo) {
        assertFalse("Siguiente debe estar deshabilitado en finanzas", SIGUIENTE.resolveFor(persona).isEnabled());
        persona.attemptsTo(clic(opcion(empleo)), escribir(campo("Ingresos netos"), "5000"),
                escribir(campo("Total ahorrado"), "50000"), fecha("1990-01-15"),
                seleccionar("Soltero"), clic(SIGUIENTE));
        seccion("Personaliza tu crédito de vivienda");
    }

    @Cuando("personaliza el préstamo con cuota {string}")
    public void personalizar(String cuota) {
        assertFalse("Siguiente debe estar deshabilitado en personalización", SIGUIENTE.resolveFor(persona).isEnabled());
        persona.attemptsTo(escribir(campo("Monto total del préstamo"), "120000"),
                seleccionar("20 años"), clic(opcion(cuota)), clic(SIGUIENTE));
    }

    @Entonces("se muestran los resultados de la simulación")
    public void resultados() {
        seccion("Tus resultados");
        assertTrue(CAPACIDAD.resolveFor(persona).isDisplayed());
    }

    @Cuando("consulta su capacidad y completa sus datos ficticios")
    public void capacidad() {
        persona.attemptsTo(clic(CAPACIDAD));
        seccion("Tu capacidad real");
        persona.attemptsTo(escribir(campo("Nombre completo"), "Prueba Automatizada"),
                escribir(campo("Documento de identidad"), "0000000000"),
                escribir(campo("Correo electrónico @"), "prueba@example.com"),
                escribir(campo("+57 (000) 000 00 00"), "0999999999"),
                escribir(campo("Compañía de tecnología S.A.S"), "Empresa de prueba"), clic(SIGUIENTE));
        seccion("Quiero que me Contacten");
    }

    @Cuando("elige contacto por {string} en la {string}")
    public void contacto(String contacto, String horario) {
        persona.attemptsTo(clic(radio("preferredTime", horario)), clic(radio("contactMethod", contacto)), clic(SIGUIENTE));
        seccion("Confirmación");
    }

    @Entonces("la confirmación resume el proyecto de {string} y los datos ingresados")
    public void resumen(String ciudad) {
        assertTrue("No se encontró la ciudad en el resumen", valorPresente(ciudad));
        assertTrue("No se encontró el nombre en el resumen", valorPresente("Prueba Automatizada"));
        assertTrue("No se encontró el correo en el resumen", valorPresente("prueba@example.com"));
        assertTrue("No se encontró el préstamo en el resumen", valorPresente("$120,000.00"));
    }

    @Entonces("puede confirmar la información sin enviar la solicitud")
    public void confirmarSinEnviar() {
        assertFalse("Enviar debe estar deshabilitado antes de confirmar", ENVIAR.resolveFor(persona).isEnabled());
        persona.attemptsTo(conPausa(Scroll.to(CONFIRMAR)), clic(CONFIRMAR));
        assertTrue("Enviar debe habilitarse al confirmar", ENVIAR.resolveFor(persona).isEnabled());
    }

    @Cuando("vuelve al proyecto")
    public void volver() {
        persona.attemptsTo(clic(VOLVER));
        seccion("Tu proyecto de vivienda");
    }

    @Entonces("se conservan {string}, {string} y {string}")
    public void datosConservados(String solicitud, String vivienda, String ciudad) {
        assertTrue("Se perdió el tipo de solicitud al volver", opcion(solicitud).resolveFor(persona).isSelected());
        assertTrue("Se perdió el tipo de vivienda al volver", opcion(vivienda).resolveFor(persona).isSelected());
        assertEquals("Se perdió la ciudad al volver", ciudad, SELECTOR.resolveFor(persona).getValue());
    }

    @AfterStep
    public void pausaEntrePasos() throws InterruptedException {
        Thread.sleep(1200);
    }

    private void seccion(String titulo) {
        new WebDriverWait(as(persona).getDriver(), Duration.ofSeconds(10))
                .until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector("main h2"), titulo));
        assertEquals(titulo, TITULO.resolveFor(persona).getText().trim());
    }

    private boolean valorPresente(String valor) {
        return as(persona).getDriver().findElements(By.cssSelector("main input"))
                .stream().anyMatch(elemento -> valor.equals(elemento.getAttribute("value")));
    }
}
