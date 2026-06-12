package com.demo.testim.tasks;

import com.demo.testim.interactions.*;
import com.demo.testim.models.DatosViaje;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

public class AgendarViaje implements Task {

    private final DatosViaje datosViaje;

    public AgendarViaje(DatosViaje datosViaje) {
        this.datosViaje = datosViaje;
    }

    public static AgendarViaje conLosDatos(DatosViaje datosViaje) {
        return new AgendarViaje(datosViaje);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                NavegarAlSitio.spaceAndBeyond(),
                IngresarFechas.con(datosViaje.fechaIda(), datosViaje.fechaRegreso()),
                SeleccionarPasajeros.con(datosViaje.adultos(), datosViaje.ninos()),
                IngresarCodigoPromocional.con(datosViaje.codigoPromocional()),
                BuscarDestinos.disponibles(),
                CargarMasDestinos.ahora(),
                FiltrarPrecio.conValorMaximo(datosViaje.precioMaximo()),
                SeleccionarDestino.porNombre(datosViaje.destino()),
                CompletarFormulario.con(
                        datosViaje.datosPersonales().nombre(),
                        datosViaje.datosPersonales().email(),
                        datosViaje.datosPersonales().ssn(),
                        datosViaje.datosPersonales().telefono()
                ),
                CargarArchivo.desde(datosViaje.archivoPath()),
                AceptarTerminos.ahora(),
                RealizarPago.ahora()
        );
    }
}
