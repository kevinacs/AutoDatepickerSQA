package org.example.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.interactions.CambiarAlFrame;
import org.example.interactions.SalirDelFrame;
import org.example.userinterfaces.DatepickerPage;

import java.util.HashMap;
import java.util.Map;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SeleccionarFecha implements Task {

    private final String dia;
    private final String mes;
    private final String anio;

    public SeleccionarFecha(String dia, String mes, String anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    public static SeleccionarFecha enElCalendario(String dia, String mes, String anio) {
        return new SeleccionarFecha(dia, mes, anio);
    }

    private static final Map<String, Integer> MES_NUMERICO = new HashMap<>();
    static {
        MES_NUMERICO.put("January", 1);
        MES_NUMERICO.put("February", 2);
        MES_NUMERICO.put("March", 3);
        MES_NUMERICO.put("April", 4);
        MES_NUMERICO.put("May", 5);
        MES_NUMERICO.put("June", 6);
        MES_NUMERICO.put("July", 7);
        MES_NUMERICO.put("August", 8);
        MES_NUMERICO.put("September", 9);
        MES_NUMERICO.put("October", 10);
        MES_NUMERICO.put("November", 11);
        MES_NUMERICO.put("December", 12);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(DatepickerPage.FRAME_ELEMENT, isVisible()).forNoMoreThan(10).seconds(),
                CambiarAlFrame.ubicadoPorId(DatepickerPage.FRAME),
                WaitUntil.the(DatepickerPage.INPUT_DATE, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(DatepickerPage.INPUT_DATE)
        );

        // Esperar a que el calendario esté visible
        actor.attemptsTo(
                WaitUntil.the(DatepickerPage.MONTH_SELECT, isVisible()).forNoMoreThan(5).seconds(),
                WaitUntil.the(DatepickerPage.YEAR_SELECT, isVisible()).forNoMoreThan(5).seconds()
        );

        // Obtener mes y año actual
        String mesActualTexto = Text.of(DatepickerPage.MONTH_SELECT).answeredBy(actor).trim();
        String anioActualTexto = Text.of(DatepickerPage.YEAR_SELECT).answeredBy(actor).trim();

        int mesActual = MES_NUMERICO.get(mesActualTexto);
        int anioActual = Integer.parseInt(anioActualTexto);

        int mesObjetivo = MES_NUMERICO.get(mes);
        int anioObjetivo = Integer.parseInt(anio);

        // Calcular cuántos clics de "next" se necesitan
        int clics = ((anioObjetivo - anioActual) * 12) + (mesObjetivo - mesActual);

        for (int i = 0; i < clics; i++) {
            actor.attemptsTo(
                    Click.on(DatepickerPage.NEXT_BUTTON),
                    WaitUntil.the(DatepickerPage.MONTH_SELECT, isVisible()).forNoMoreThan(2).seconds()
            );
        }

        // Seleccionar el día
        actor.attemptsTo(
                Click.on(DatepickerPage.DAY(dia)),
                SalirDelFrame.alContextoPrincipal()
        );
    }
}
