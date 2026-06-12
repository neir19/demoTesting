package com.demo.testim.interactions;

import com.demo.testim.ui.PaginaFormulario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;

public class RealizarPago implements Interaction {

    public static RealizarPago ahora() {
        return new RealizarPago();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PaginaFormulario.BOTON_PAY_NOW)
        );
    }
}
