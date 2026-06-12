package com.demo.testim.interactions;

import com.demo.testim.ui.PaginaDestinos;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;

public class CargarMasDestinos implements Interaction {

    public static CargarMasDestinos ahora() {
        return new CargarMasDestinos();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PaginaDestinos.BOTON_LOAD_MORE)
        );
    }
}
