package com.demo.testim.interactions;

import com.demo.testim.ui.PaginaFormulario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class IngresarCodigoPromocional implements Interaction {

    private final String codigo;

    public IngresarCodigoPromocional(String codigo) {
        this.codigo = codigo;
    }

    public static IngresarCodigoPromocional con(String codigo) {
        return new IngresarCodigoPromocional(codigo);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(codigo).into(PaginaFormulario.CAMPO_PROMO),
                Click.on(PaginaFormulario.BOTON_APPLY_PROMO)
        );
    }
}
