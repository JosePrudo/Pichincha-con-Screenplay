package com.pichincha.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class Simulador {
    public static final Target TITULO = Target.the("título de la sección").located(By.cssSelector("main h2"));
    public static final Target SIGUIENTE = boton("Siguiente");
    public static final Target VOLVER = boton("Volver");
    public static final Target CAPACIDAD = boton("¿Quieres conocer tu capacidad real?");
    public static final Target ENVIAR = boton("Aceptar y Enviar");
    public static final Target CONFIRMAR = Target.the("confirmación de información")
            .located(By.cssSelector("label[for='confirmInformation']"));
    public static final Target SELECTOR = Target.the("lista de opciones").located(By.cssSelector("main select"));
    public static final Target FECHA = Target.the("fecha de nacimiento").located(By.cssSelector("input[type='date']"));

    private Simulador() {
    }

    public static Target boton(String texto) {
        return Target.the("botón " + texto)
                .located(By.xpath("//button[normalize-space(.)='" + texto + "']"));
    }

    public static Target opcion(String id) {
        return Target.the("opción " + id).located(By.id(id));
    }

    public static Target campo(String placeholder) {
        return Target.the(placeholder).located(By.cssSelector("input[placeholder='" + placeholder + "']"));
    }

    public static Target radio(String nombre, String valor) {
        return Target.the(nombre + " " + valor)
                .located(By.cssSelector("input[name='" + nombre + "'][value='" + valor + "']"));
    }
}
