package com.demo.testim.interactions;

import com.demo.testim.ui.PaginaDestinos;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;

public class SeleccionarDestino implements Interaction {

    private final String nombreDestino;

    public SeleccionarDestino(String nombreDestino) {
        this.nombreDestino = nombreDestino;
    }

    public static SeleccionarDestino porNombre(String nombreDestino) {
        return new SeleccionarDestino(nombreDestino);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PaginaDestinos.TARJETA_DESTINO.of(nombreDestino))
        );
    }
}
