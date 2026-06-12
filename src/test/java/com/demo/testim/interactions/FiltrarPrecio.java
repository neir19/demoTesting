package com.demo.testim.interactions;

import com.demo.testim.ui.PaginaDestinos;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SendKeys;
import org.openqa.selenium.Keys;

public class FiltrarPrecio implements Interaction {

    private final int precioMaximo;

    public FiltrarPrecio(int precioMaximo) {
        this.precioMaximo = precioMaximo;
    }

    public static FiltrarPrecio conValorMaximo(int precioMaximo) {
        return new FiltrarPrecio(precioMaximo);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PaginaDestinos.CAMPO_PRECIO),
                Clear.field(PaginaDestinos.CAMPO_PRECIO),
                Enter.theValue(String.valueOf(precioMaximo)).into(PaginaDestinos.CAMPO_PRECIO),
                SendKeys.of(Keys.ENTER).into(PaginaDestinos.CAMPO_PRECIO)
        );
    }
}
