package com.demo.testim.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

public class NavegarAlSitio implements Task {

    public static NavegarAlSitio spaceAndBeyond() {
        return new NavegarAlSitio();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Open.url("https://demo.testim.io/")
        );
    }
}
