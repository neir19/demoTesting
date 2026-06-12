package com.demo.testim.interactions;

import com.demo.testim.ui.PaginaFormulario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;

public class AceptarTerminos implements Interaction {

    public static AceptarTerminos ahora() {
        return new AceptarTerminos();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PaginaFormulario.CHECKBOX_TERMINOS)
        );
    }
}
