package com.pichincha;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(features = "src/test/resources/features/secciones.feature", glue = "com.pichincha.steps", tags = "@confirmacion")
public class ConfirmacionIT {
}
