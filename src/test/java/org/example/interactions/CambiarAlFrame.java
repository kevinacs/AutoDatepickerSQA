package org.example.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

public class CambiarAlFrame implements Interaction {

    private final String frameId;

    public CambiarAlFrame(String frameId) {
        this.frameId = frameId;
    }

    public static CambiarAlFrame ubicadoPorId(String frameId) {
        return new CambiarAlFrame(frameId);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        driver.switchTo().frame(driver.findElement(By.className(frameId)));
    }
}

