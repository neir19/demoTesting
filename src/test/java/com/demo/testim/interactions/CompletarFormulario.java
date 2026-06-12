package com.demo.testim.interactions;

import com.demo.testim.ui.PaginaFormulario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Enter;

public class CompletarFormulario implements Interaction {

    private final String nombre;
    private final String email;
    private final String ssn;
    private final String telefono;

    public CompletarFormulario(String nombre, String email, String ssn, String telefono) {
        this.nombre = nombre;
        this.email = email;
        this.ssn = ssn;
        this.telefono = telefono;
    }

    public static CompletarFormulario con(String nombre, String email, String ssn, String telefono) {
        return new CompletarFormulario(nombre, email, ssn, telefono);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(nombre).into(PaginaFormulario.CAMPO_NOMBRE),
                Enter.theValue(email).into(PaginaFormulario.CAMPO_EMAIL),
                Enter.theValue(ssn).into(PaginaFormulario.CAMPO_SSN),
                Enter.theValue(telefono).into(PaginaFormulario.CAMPO_TELEFONO)
        );
    }
}
