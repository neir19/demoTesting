package com.demo.testim.questions;

import com.demo.testim.ui.PaginaFormulario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;

public class MensajeConfirmacion implements Question<Boolean> {

    private final String mensajeEsperado;

    public MensajeConfirmacion(String mensajeEsperado) {
        this.mensajeEsperado = mensajeEsperado;
    }

    public static MensajeConfirmacion es(String mensajeEsperado) {
        return new MensajeConfirmacion(mensajeEsperado);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return Visibility.of(PaginaFormulario.MENSAJE_CONFIRMACION)
                .answeredBy(actor);
    }
}
