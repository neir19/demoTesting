package com.demo.testim.interactions;

import com.demo.testim.ui.PaginaInicio;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SendKeys;
import org.openqa.selenium.Keys;

public class IngresarFechas implements Interaction {

    private final String fechaPartida;
    private final String fechaRegreso;

    public IngresarFechas(String fechaPartida, String fechaRegreso) {
        this.fechaPartida = fechaPartida;
        this.fechaRegreso = fechaRegreso;
    }

    public static IngresarFechas con(String fechaPartida, String fechaRegreso) {
        return new IngresarFechas(fechaPartida, fechaRegreso);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PaginaInicio.CAMPO_FECHA_PARTIDA),
                SendKeys.of(Keys.chord(Keys.CONTROL, "a")).into(PaginaInicio.CAMPO_FECHA_PARTIDA),
                SendKeys.of(fechaPartida).into(PaginaInicio.CAMPO_FECHA_PARTIDA),
                SendKeys.of(Keys.ENTER).into(PaginaInicio.CAMPO_FECHA_PARTIDA),
                Click.on(PaginaInicio.CAMPO_FECHA_REGRESO),
                SendKeys.of(Keys.chord(Keys.CONTROL, "a")).into(PaginaInicio.CAMPO_FECHA_REGRESO),
                SendKeys.of(fechaRegreso).into(PaginaInicio.CAMPO_FECHA_REGRESO),
                SendKeys.of(Keys.ENTER).into(PaginaInicio.CAMPO_FECHA_REGRESO)
        );
    }
}
