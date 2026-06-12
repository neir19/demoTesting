package com.demo.testim.interactions;

import com.demo.testim.ui.PaginaInicio;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;

public class BuscarDestinos implements Interaction {

    public static BuscarDestinos disponibles() {
        return new BuscarDestinos();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PaginaInicio.BOTON_SELECT_DESTINATION)
        );
    }
}
