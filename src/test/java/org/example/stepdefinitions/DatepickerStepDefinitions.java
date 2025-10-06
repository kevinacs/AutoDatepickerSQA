package org.example.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.*;
import static org.hamcrest.Matchers.*;

import org.example.tasks.SeleccionarFecha;
import org.example.tasks.SeleccionarFechaProximoMes;
import org.example.questions.EsEditable;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.actions.Open;
import org.example.userinterfaces.DatepickerPage;
import org.example.interactions.CambiarAlFrame;
import org.example.interactions.SalirDelFrame;

public class DatepickerStepDefinitions {

    @Before
    public void setUp() {
        OnStage.setTheStage(new OnlineCast());
    }

    // -----------------------
    // ESCENARIO 1: Fecha específica
    // ------------------------
    @Given("que Kevin accede a la página del datepicker")
    public void abrirPaginaDatepicker() {
        OnStage.theActorCalled("Kevin").wasAbleTo(
                Open.url("https://jqueryui.com/datepicker/")
        );
    }

    @When("selecciona la fecha {string} del mes {string} del año {string}")
    public void seleccionarFecha(String dia, String mes, String anio) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                SeleccionarFecha.enElCalendario(dia, mes, anio)
        );
    }

    @Then("debería ver la fecha {string} en el campo de entrada")
    public void validarFechaExacta(String fechaEsperada) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                CambiarAlFrame.ubicadoPorId(DatepickerPage.FRAME),
                Ensure.that(DatepickerPage.INPUT_DATE).value().isEqualTo(fechaEsperada),
                SalirDelFrame.alContextoPrincipal()
        );
    }

    // -------------------------
    // ESCENARIO 2: Próximo mes
    // -------------------------
    @When("selecciona la fecha {string} del próximo mes")
    public void seleccionarFechaProximoMes(String dia) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                SeleccionarFechaProximoMes.dia(dia)
        );
    }

    @Then("debería ver el día {string} en el campo de entrada")
    public void validarFechaContieneDia(String diaEsperado) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                CambiarAlFrame.ubicadoPorId(DatepickerPage.FRAME),
                Ensure.that(DatepickerPage.INPUT_DATE).value().contains("/" + diaEsperado + "/"),
                SalirDelFrame.alContextoPrincipal()
        );
    }

    // -------------------------
    // ESCENARIO 3: Validar campo no editable
    // ---------------------------
    @Then("el campo de fecha debería estar deshabilitado para edición manual")
    public void verificarCampoNoEditable() {
        OnStage.theActorInTheSpotlight().should(
                seeThat("el campo no se puede editar manualmente",
                        EsEditable.elCampoDeFecha(), is(false)
                )
        );
    }
}
