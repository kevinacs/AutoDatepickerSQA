package org.example.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

public class AbrirDatepicker {

    public static Task url() {
        return Task.where("{actor} abre la página del datepicker",
                Open.url("https://jqueryui.com/datepicker/")
        );
    }
}
