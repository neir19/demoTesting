package com.demo.testim.interactions;

import com.demo.testim.ui.PaginaInicio;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;

public class SeleccionarPasajeros implements Interaction {

    private final int adultos;
    private final int ninos;

    public SeleccionarPasajeros(int adultos, int ninos) {
        this.adultos = adultos;
        this.ninos = ninos;
    }

    public static SeleccionarPasajeros con(int adultos, int ninos) {
        return new SeleccionarPasajeros(adultos, ninos);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PaginaInicio.DROPDOWN_ADULTOS),
                Click.on(PaginaInicio.SELECT_ADULTOS.of(String.valueOf(adultos))),
                Click.on(PaginaInicio.DROPDOWN_NINOS),
                Click.on(PaginaInicio.SELECT_NINOS.of(String.valueOf(ninos)))
        );
    }
}
