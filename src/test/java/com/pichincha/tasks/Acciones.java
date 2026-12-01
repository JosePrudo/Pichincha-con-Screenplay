package com.pichincha.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.annotations.Step;
import org.openqa.selenium.JavascriptExecutor;

import static com.pichincha.ui.Simulador.*;

public final class Acciones {
    private Acciones() {
    }

    public static Performable abrir() {
        return conPausa(Open.url(System.getProperty("simulador.url",
                "https://brave-mud-0605ba20f.3.azurestaticapps.net/")));
    }

    public static Performable clic(Target target) {
        return conPausa(Click.on(target));
    }

    public static Performable escribir(Target target, String valor) {
        return conPausa(Enter.theValue(valor).into(target));
    }

    public static Performable seleccionar(String texto) {
        return conPausa(SelectFromOptions.byVisibleText(texto).from(SELECTOR));
    }

    public static Performable fecha(String valor) {
        return conPausa(new Interaction() {
            @Override
            public <T extends Actor> void performAs(T actor) {
                ((JavascriptExecutor) BrowseTheWeb.as(actor).getDriver()).executeScript(
                        "arguments[0].value = arguments[1];"
                                + "arguments[0].dispatchEvent(new Event('input', {bubbles:true}));"
                                + "arguments[0].dispatchEvent(new Event('change', {bubbles:true}));",
                        FECHA.resolveFor(actor), valor);
            }
        });
    }

    public static Performable conPausa(Performable accion) {
        return Tasks.instrumented(AccionConPausa.class, accion);
    }

    public static class AccionConPausa implements Interaction {
        private final Performable accion;

        public AccionConPausa(Performable accion) {
            this.accion = accion;
        }

        @Override
        @Step("{0}")
        public <T extends Actor> void performAs(T actor) {
            actor.attemptsTo(accion);
            try {
                Thread.sleep(1200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException("Se interrumpió la pausa entre acciones", e);
            }
        }
    }
}
