package com.demo.testim.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaFormulario {

    public static final Target CAMPO_NOMBRE = Target.the("campo nombre")
            .locatedBy("//span[text()='Name']/preceding-sibling::input");

    public static final Target CAMPO_EMAIL = Target.the("campo email")
            .locatedBy("//span[text()='Email Address']/preceding-sibling::input");

    public static final Target CAMPO_SSN = Target.the("campo SSN")
            .locatedBy("//span[text()='Social Security Number']/preceding-sibling::input");

    public static final Target CAMPO_TELEFONO = Target.the("campo telefono")
            .locatedBy("//span[text()='Phone Number']/preceding-sibling::input");

    public static final Target AREA_ADJUNTAR = Target.the("area de adjuntar archivo")
            .locatedBy("//div[contains(@class,'dropzone')]//input[@type='file']");

    public static final Target CAMPO_PROMO = Target.the("campo codigo promocional")
            .locatedBy("//input[@name='promo']");

    public static final Target CHECKBOX_TERMINOS = Target.the("checkbox terminos y condiciones")
            .locatedBy("//span[text()='I agree to the terms and conditions']/parent::label");

    public static final Target BOTON_APPLY_PROMO = Target.the("boton Apply promocion")
            .locatedBy("//button[contains(.,'Apply')]");

    public static final Target BOTON_PAY_NOW = Target.the("boton Pay now")
            .locatedBy("//button[contains(.,'Pay now')]");

    public static final Target MENSAJE_CONFIRMACION = Target.the("mensaje de confirmacion")
            .locatedBy("//button[contains(.,'Booked')]");
}
