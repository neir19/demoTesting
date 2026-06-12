package com.demo.testim.interactions;

import com.demo.testim.ui.PaginaFormulario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Upload;

import java.nio.file.Path;
import java.nio.file.Paths;

public class CargarArchivo implements Interaction {

    private final String rutaArchivo;

    public CargarArchivo(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    public static CargarArchivo desde(String rutaArchivo) {
        return new CargarArchivo(rutaArchivo);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Path archivo = Paths.get(rutaArchivo).toAbsolutePath();
        actor.attemptsTo(
                Upload.theFile(archivo).to(PaginaFormulario.AREA_ADJUNTAR)
        );
    }
}
