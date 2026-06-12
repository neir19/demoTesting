package com.demo.testim.stepdefinitions;

import com.demo.testim.interactions.*;
import com.demo.testim.questions.MensajeConfirmacion;
import com.demo.testim.tasks.NavegarAlSitio;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.annotations.Managed;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.is;

public class AgendarViajeStepDefinitions {

    @net.thucydides.core.annotations.Managed
    private WebDriver navegador;

    private final Actor actor = Actor.named("Usuario");

    @Before
    public void setUp() {
        actor.can(BrowseTheWeb.with(navegador));
    }

    @Dado("el usuario abre el sitio web de Space & Beyond")
    public void abrirSitioWeb() {
        actor.attemptsTo(NavegarAlSitio.spaceAndBeyond());
    }

    @Cuando("ingresa la fecha de partida {string} y fecha de regreso {string}")
    public void ingresarFechas(String fechaPartida, String fechaRegreso) {
        actor.attemptsTo(IngresarFechas.con(fechaPartida, fechaRegreso));
    }

    @Y("selecciona {int} adulto\\(s) y {int} nino\\(s)")
    public void seleccionarPasajeros(int adultos, int ninos) {
        actor.attemptsTo(SeleccionarPasajeros.con(adultos, ninos));
    }

    @Y("ingresa el codigo promocional {string}")
    public void ingresarCodigoPromocional(String codigo) {
        actor.attemptsTo(IngresarCodigoPromocional.con(codigo));
    }

    @Y("busca destinos disponibles")
    public void buscarDestinos() {
        actor.attemptsTo(BuscarDestinos.disponibles());
    }

    @Y("carga mas destinos")
    public void cargarMasDestinos() {
        actor.attemptsTo(CargarMasDestinos.ahora());
    }

    @Y("filtra por precio maximo de {int}")
    public void filtrarPorPrecio(int precioMaximo) {
        actor.attemptsTo(FiltrarPrecio.conValorMaximo(precioMaximo));
    }

    @Y("selecciona el destino {string}")
    public void seleccionarDestino(String destino) {
        actor.attemptsTo(SeleccionarDestino.porNombre(destino));
    }

    @Y("completa el formulario con nombre {string}, email {string}, SSN {string} y telefono {string}")
    public void completarFormulario(String nombre, String email, String ssn, String telefono) {
        actor.attemptsTo(CompletarFormulario.con(nombre, email, ssn, telefono));
    }

    @Y("adjunta el archivo {string}")
    public void adjuntarArchivo(String ruta) {
        actor.attemptsTo(CargarArchivo.desde(ruta));
    }

    @Y("acepta los terminos y condiciones")
    public void aceptarTerminos() {
        actor.attemptsTo(AceptarTerminos.ahora());
    }

    @Y("realiza el pago")
    public void realizarPago() {
        actor.attemptsTo(RealizarPago.ahora());
    }

    @Entonces("deberia ver el mensaje {string}")
    public void validarMensaje(String mensajeEsperado) {
        actor.should(
                seeThat(MensajeConfirmacion.es(mensajeEsperado), is(true))
        );
    }
}
