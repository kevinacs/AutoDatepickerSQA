package org.example.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.interactions.CambiarAlFrame;
import org.example.interactions.SalirDelFrame;
import org.example.userinterfaces.DatepickerPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SeleccionarFechaProximoMes implements Task {

    private final String dia;

    public SeleccionarFechaProximoMes(String dia) {
        this.dia = dia;
    }

    public static SeleccionarFechaProximoMes dia(String dia) {
        return new SeleccionarFechaProximoMes(dia);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        // Esperar y cambiar al iframe
        actor.attemptsTo(
                WaitUntil.the(DatepickerPage.FRAME_ELEMENT, isVisible()).forNoMoreThan(10).seconds(),
                CambiarAlFrame.ubicadoPorId(DatepickerPage.FRAME),

                WaitUntil.the(DatepickerPage.INPUT_DATE, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(DatepickerPage.INPUT_DATE),

                WaitUntil.the(DatepickerPage.MONTH_SELECT, isVisible()).forNoMoreThan(5).seconds()
        );

        // Leer el mes actual
        String mesAntes = Text.of(DatepickerPage.MONTH_SELECT).answeredBy(actor);

        // Hacer clic en el botón "mes siguiente"
        actor.attemptsTo(
                Click.on(DatepickerPage.NEXT_BUTTON),

                // Esperar a que el calendario se actualice
                WaitUntil.the(DatepickerPage.MONTH_SELECT, isVisible()).forNoMoreThan(5).seconds()
        );

        // Leer el mes después del cambio
        String mesDespues = Text.of(DatepickerPage.MONTH_SELECT).answeredBy(actor);

        // Verificación de cambio y selección del día
        if (!mesAntes.equals(mesDespues)) {
            actor.attemptsTo(
                    Click.on(DatepickerPage.DAY(dia))
            );
        } else {
            throw new RuntimeException("El mes no cambió después de hacer clic en 'Next'. mesAntes = "
                    + mesAntes + ", mesDespues = " + mesDespues);
        }

        // Regresar al contexto principal
        actor.attemptsTo(
                SalirDelFrame.alContextoPrincipal()
        );
    }
}
