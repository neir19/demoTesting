package com.demo.testim.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaInicio {

    public static final Target URL = Target.the("url de Space & Beyond")
            .locatedBy("https://demo.testim.io/");

    public static final Target CAMPO_FECHA_PARTIDA = Target.the("campo fecha de partida")
            .locatedBy("(//div[contains(@class,'date-picker-box')])[1]//input");

    public static final Target CAMPO_FECHA_REGRESO = Target.the("campo fecha de regreso")
            .locatedBy("(//div[contains(@class,'date-picker-box')])[2]//input");

    public static final Target SELECT_ADULTOS = Target.the("selector de adultos")
            .locatedBy("(//div[contains(@class,'dropdown-size-2')])[1]//li[text()='{0}']");

    public static final Target SELECT_NINOS = Target.the("selector de ninos")
            .locatedBy("(//div[contains(@class,'dropdown-size-2')])[2]//li[text()='{0}']");

    public static final Target BOTON_SELECT_DESTINATION = Target.the("boton Select Destination")
            .locatedBy("//button[contains(.,'Select Destination')]");

    public static final Target DROPDOWN_ADULTOS = Target.the("dropdown adultos")
            .locatedBy("(//div[contains(@class,'dropdown-size-2')])[1]");

    public static final Target DROPDOWN_NINOS = Target.the("dropdown ninos")
            .locatedBy("(//div[contains(@class,'dropdown-size-2')])[2]");
}
