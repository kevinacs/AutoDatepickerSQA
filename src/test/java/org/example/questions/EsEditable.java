package org.example.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EsEditable implements Question<Boolean> {

    public static EsEditable elCampoDeFecha() {
        return new EsEditable();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        // Esperar explícitamente la presencia del iframe
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("demo-frame")));

        // Hacer switch al iframe
        driver.switchTo().frame(driver.findElement(By.className("demo-frame")));

        // Buscar el input
        WebElement input = driver.findElement(By.id("datepicker"));

        // Verificar si es editable
        boolean esEditable = input.isEnabled() && input.getAttribute("readonly") == null;

        // Regresar al contexto principal
        driver.switchTo().defaultContent();

        return esEditable;
    }
}
