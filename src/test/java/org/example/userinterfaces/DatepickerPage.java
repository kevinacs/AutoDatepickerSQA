package org.example.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class DatepickerPage {

    // Nombre del iframe
    public static final String FRAME = "demo-frame";

    // También necesitas esto como Target para esperar visibilidad
    public static final Target FRAME_ELEMENT = Target.the("iframe del datepicker")
            .located(By.className("demo-frame"));

    public static final Target INPUT_DATE = Target.the("campo de fecha")
            .located(By.id("datepicker"));

    public static final Target NEXT_BUTTON = Target.the("botón para mes siguiente")
            .located(By.cssSelector(".ui-datepicker-next"));

    public static Target DAY(String day) {
        return Target.the("día del calendario")
                .located(By.xpath("//a[text()='" + day + "']"));
    }

    public static final Target MONTH_SELECT = Target.the("selector de mes")
            .located(By.className("ui-datepicker-month"));

    public static final Target YEAR_SELECT = Target.the("selector de año")
            .located(By.className("ui-datepicker-year"));
}
